package com.vinay.bookmyshow.services;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import com.vinay.bookmyshow.models.Booking;
import com.vinay.bookmyshow.models.BookingStatus;
import com.vinay.bookmyshow.models.Show;
import com.vinay.bookmyshow.models.ShowSeat;
import com.vinay.bookmyshow.models.ShowSeatStatus;
import com.vinay.bookmyshow.models.User;
import com.vinay.bookmyshow.repositories.BookingRepository;
import com.vinay.bookmyshow.repositories.ShowRepository;
import com.vinay.bookmyshow.repositories.ShowSeatRepository;
import com.vinay.bookmyshow.repositories.UserRepository;

@Service 
public class BookingService {
    private UserRepository userRepository;
    private ShowRepository showRepository;
    private ShowSeatRepository showSeatRepository;
    private BookingRepository bookingRepository;
    private PriceCalculatorService priceCalculatorService;

    @Autowired 
    public BookingService(
        UserRepository userRepository,
        ShowRepository showRepository,
        ShowSeatRepository showSeatRepository,
        BookingRepository bookingRepository,
        PriceCalculatorService priceCalculatorService
    ) {
        this.userRepository = userRepository;
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
        this.bookingRepository = bookingRepository;
        this.priceCalculatorService = priceCalculatorService;
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public Booking bookTicket(
        List<Long> ShowSeatIds,
        Long showId,
        Long userId
    ) {
        // 1. Get a user with userid
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isEmpty()) {
            throw new RuntimeException(("User not found!"));
        }
        User bookedBy = optionalUser.get();

        // 2. Get the corresponding show with ShowId
        Optional<Show> optionalShow = showRepository.findById(showId);
        if (optionalShow.isEmpty()) {
            throw new RuntimeException("Show not found");
        }
        Show bookeShow = optionalShow.get();

        // ---------  TAKE LOCK ----------------
        // 3, Get ShowSeat with showSeatIds
        List<ShowSeat> showSeats = showSeatRepository.findAllById(ShowSeatIds);

        // 4. chekck if all the show seats are available
        // 5. If no, throw an error
        for (ShowSeat showSeat: showSeats) {
            if (
                !(showSeat.getShowSeatStatus().equals(ShowSeatStatus.EMPTY) ||
                showSeat.getShowSeatStatus().equals(ShowSeatStatus.BLOCKED) && 
                Duration.between(showSeat.getBlockedAt().toInstant(), new Date().toInstant()).toMinutes() > 15)
            ) {
                throw new RuntimeException("Not all selected seats are available.");
            }
        }

        // 6. If yes, mark all the show seats as blocked
        List<ShowSeat> savedShowSeats = new ArrayList<>();
        for (ShowSeat showSeat: showSeats) {
            showSeat.setShowSeatStatus(ShowSeatStatus.BLOCKED);
            showSeat.setBlockedAt(new Date());

            // 7. Save updated show seats in the database
            ShowSeat savedShowSeat = showSeatRepository.save(showSeat);
            savedShowSeats.add(savedShowSeat);
        }

        // ---------  RELEASE LOCK ----------------
        // 8. Create the Booking object and add the details
        Booking booking = new Booking();
        booking.setBookedAt(new Date());
        booking.setBookingStatus(BookingStatus.PENDING);
        booking.setShow(bookeShow);
        booking.setUser(bookedBy);
        booking.setShowSeats(savedShowSeats);
        booking.setAmount(priceCalculatorService.calulcatePrice(savedShowSeats, bookeShow));
        booking.setPayments(new ArrayList<>());

        // 9. Save it in the db
        Booking savedBooking = bookingRepository.save(booking);

        // 10. return the Booking object
        return savedBooking;
    }
}

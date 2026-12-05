package com.vinay.bookmyshow.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.vinay.bookmyshow.dtos.BookMovieRequestDTO;
import com.vinay.bookmyshow.dtos.BookMovieResponseDTO;
import com.vinay.bookmyshow.dtos.ResponseStatus;
import com.vinay.bookmyshow.models.Booking;
import com.vinay.bookmyshow.services.BookingService;

@Controller 
public class BookingController {
    private BookingService bookingService;

    @Autowired 
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
    
    public BookMovieResponseDTO bookTicket(BookMovieRequestDTO bookMovieRequestDTO) {
        BookMovieResponseDTO response = new BookMovieResponseDTO();

        try {
            Booking bookingObj = bookingService.bookTicket(
                bookMovieRequestDTO.getShowSeatIds(),
                bookMovieRequestDTO.getShowId(),
                bookMovieRequestDTO.getUserId()
            );

            response.setAmount(bookingObj.getAmount());
            response.setBookingId(bookingObj.getId());
            response.setResponseStatus(ResponseStatus.SUCCESS);

        } catch (Exception e) {
            response.setResponseStatus(ResponseStatus.FAILURE);
        }

        return response;
    }
}

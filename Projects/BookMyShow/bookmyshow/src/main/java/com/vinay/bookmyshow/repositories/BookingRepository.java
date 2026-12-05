package com.vinay.bookmyshow.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vinay.bookmyshow.models.Booking;

@Repository 
public interface BookingRepository extends JpaRepository<Booking, Long> {
    Booking save(Booking entity);
}

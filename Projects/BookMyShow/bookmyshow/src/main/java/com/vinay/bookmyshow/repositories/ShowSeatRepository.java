package com.vinay.bookmyshow.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vinay.bookmyshow.models.ShowSeat;
import java.util.List;

@Repository 
public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {
    List<ShowSeat> findAllById(Iterable<Long> longs);
    
    // either insert or update based on ID
    @Override
    ShowSeat save(ShowSeat entity);
}

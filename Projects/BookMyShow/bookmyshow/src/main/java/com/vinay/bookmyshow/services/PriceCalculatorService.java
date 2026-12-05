package com.vinay.bookmyshow.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinay.bookmyshow.models.Show;
import com.vinay.bookmyshow.models.ShowSeat;
import com.vinay.bookmyshow.models.ShowSeatType;
import com.vinay.bookmyshow.repositories.ShowSeatTypeRepository;

@Service 
public class PriceCalculatorService {
    private ShowSeatTypeRepository showSeatTypeRepository;
    
    @Autowired 
    public PriceCalculatorService(ShowSeatTypeRepository showSeatTypeRepository) {
        this.showSeatTypeRepository = showSeatTypeRepository;
    }

    public int calulcatePrice(List<ShowSeat> showSeats, Show show) {
        // 1. Find all the showSeatTypes for this show
        List<ShowSeatType> showSeatTypes =  showSeatTypeRepository.findAllByShow(show);


        int amount = 0;
        for (ShowSeat showSeat: showSeats) {
            for (ShowSeatType showSeatType: showSeatTypes) {
                if (showSeat.getSeat().getSeatType().equals(showSeatType.getSeatType())) {
                    amount += showSeatType.getPrice();
                }
            }
        }

        return amount;
    }
}

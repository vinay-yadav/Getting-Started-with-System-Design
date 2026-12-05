package com.vinay.bookmyshow.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class BookMovieResponseDTO {
    private ResponseStatus responseStatus;
    private int amount;

    // tentative booking Id
    private Long bookingId;

}

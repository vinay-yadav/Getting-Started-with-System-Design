package com.vinay.bookmyshow.dtos;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class BookMovieRequestDTO {
    private List<Long> ShowSeatIds;
    private Long showId;
    private Long userId;
}

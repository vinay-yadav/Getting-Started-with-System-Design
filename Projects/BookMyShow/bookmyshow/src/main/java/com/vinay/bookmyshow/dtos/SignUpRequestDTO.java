package com.vinay.bookmyshow.dtos;

import lombok.Getter;

@Getter 
@Setter
public class SignUpRequestDTO {
    private String email;
    private String password;
}

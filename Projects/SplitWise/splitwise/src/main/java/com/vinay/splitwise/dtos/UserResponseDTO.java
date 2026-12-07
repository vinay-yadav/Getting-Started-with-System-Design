package com.vinay.splitwise.dtos;

import com.vinay.splitwise.models.User;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class UserResponseDTO {
    private ResponseStatus responseStatus;
    private User user;
}

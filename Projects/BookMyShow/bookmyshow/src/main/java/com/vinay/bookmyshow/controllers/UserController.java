package com.vinay.bookmyshow.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.vinay.bookmyshow.dtos.ResponseStatus;
import com.vinay.bookmyshow.dtos.SignUpRequestDTO;
import com.vinay.bookmyshow.dtos.SignUpResponseDTO;
import com.vinay.bookmyshow.models.User;
import com.vinay.bookmyshow.services.UserService;

@Controller 
public class UserController {
    private UserService userService;

    @Autowired 
    public UserController(
        UserService userService
    ) {
        this.userService = userService;
    }

    public SignUpResponseDTO signUp(SignUpRequestDTO signUpRequestDTO) {
        SignUpResponseDTO response = new SignUpResponseDTO();

        try {
            User user = userService.signup(
                signUpRequestDTO.getEmail(),
                signUpRequestDTO.getPassword()
            );

            response.setResponseStatus(ResponseStatus.SUCCESS);
            response.setUserId(user.getId());
        } catch (Exception e) {
            response.setResponseStatus(ResponseStatus.FAILURE);
        }

        return response;
    }
}

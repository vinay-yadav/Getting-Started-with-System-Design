package com.vinay.splitwise.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.vinay.splitwise.dtos.ResponseStatus;
import com.vinay.splitwise.dtos.UserRequestDTO;
import com.vinay.splitwise.dtos.UserResponseDTO;
import com.vinay.splitwise.models.User;
import com.vinay.splitwise.services.UserService;

@Controller 
public class UserController {
    private UserService userService;

    @Autowired 
    public UserController(UserService userService) {
        this.userService = userService;
    }

    public UserResponseDTO registerUser(UserRequestDTO userRequestDTO) {
        UserResponseDTO response = new UserResponseDTO();

        try {
            User user = userService.registerUser(
                userRequestDTO.getName(),
                userRequestDTO.getPhoneNumber(),
                userRequestDTO.getPassword()
            );
            response.setUser(user);
            response.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            response.setResponseStatus(ResponseStatus.FAILURE);
        }

        return response;
    }
    
}

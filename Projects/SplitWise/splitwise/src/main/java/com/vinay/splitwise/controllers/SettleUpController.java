package com.vinay.splitwise.controllers;

import org.springframework.stereotype.Controller;

import com.vinay.splitwise.dtos.SettleUpGroupRequestDTO;
import com.vinay.splitwise.dtos.SettleUpGroupResponseDTO;
import com.vinay.splitwise.dtos.SettleUpUserRequestDTO;
import com.vinay.splitwise.dtos.SettleUpUserResponseDTO;

@Controller 
public class SettleUpController {
    public SettleUpUserResponseDTO settleUpUser(SettleUpUserRequestDTO settleUpUserRequestDTO) {
        SettleUpUserResponseDTO response = new SettleUpUserResponseDTO();

        return response;
    }

    public SettleUpGroupResponseDTO settleUpGroup(SettleUpGroupRequestDTO settleUpGroupRequestDTO) {
        SettleUpGroupResponseDTO response = new SettleUpGroupResponseDTO();

        return response;
    }
}

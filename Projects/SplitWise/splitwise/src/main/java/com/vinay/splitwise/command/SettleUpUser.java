package com.vinay.splitwise.command;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.vinay.splitwise.controllers.SettleUpController;
import com.vinay.splitwise.dtos.SettleUpUserRequestDTO;
import com.vinay.splitwise.dtos.SettleUpUserResponseDTO;
import com.vinay.splitwise.models.Expense;

@Component 
public class SettleUpUser implements Command {
    private SettleUpController settleUpController;

    @Autowired 
    public SettleUpUser(SettleUpController settleUpController) {
        this.settleUpController = settleUpController;
    }

    @Override
    public boolean match(String input) {
        List<String> words = List.of(input.split(" "));

        if (words.size() == 2 && words.get(0).equals("SettleUpUser")) {
            return true;
        }

        return false;
    }


    @Override
    public void execute(String input) {
        List<String> words = List.of(input.split(""));

        Long userId = Long.valueOf(words.get(1));

        SettleUpUserRequestDTO request = new SettleUpUserRequestDTO();
        request.setUserId(userId);

        SettleUpUserResponseDTO settleUpUserResponseDTO = settleUpController.settleUpUser(request);
    }
}

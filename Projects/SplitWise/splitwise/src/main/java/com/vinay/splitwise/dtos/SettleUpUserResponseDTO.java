package com.vinay.splitwise.dtos;

import java.util.List;

import com.vinay.splitwise.models.Expense;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class SettleUpUserResponseDTO {
    private List<Expense> transactions;
}

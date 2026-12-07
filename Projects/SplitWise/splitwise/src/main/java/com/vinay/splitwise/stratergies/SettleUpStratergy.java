package com.vinay.splitwise.stratergies;

import java.util.List;

import org.springframework.stereotype.Component;

import com.vinay.splitwise.models.Expense;

@Component 
public interface SettleUpStratergy {
    public List<Expense> settleUp(List<Expense> expenses);
}

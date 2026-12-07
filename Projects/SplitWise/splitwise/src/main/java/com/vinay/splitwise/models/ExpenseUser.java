package com.vinay.splitwise.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity 
@Getter 
@Setter 
public class ExpenseUser extends BaseModel {
    private int amount;

    @ManyToOne 
    private Expense expense;

    @ManyToOne 
    private User user;
    
    @Enumerated(EnumType.ORDINAL)
    private ExpenseUserType excExpenseUserType;
}

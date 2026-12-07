package com.vinay.splitwise.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vinay.splitwise.models.Expense;
import com.vinay.splitwise.models.Group;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findAllByGroup(Group group);
}

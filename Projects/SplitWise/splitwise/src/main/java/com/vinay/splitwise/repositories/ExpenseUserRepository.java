package com.vinay.splitwise.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vinay.splitwise.models.ExpenseUser;
import com.vinay.splitwise.models.User;

import java.util.List;


public interface ExpenseUserRepository extends JpaRepository<ExpenseUser, Long> {
    List<ExpenseUser> findByUser(User user);
}

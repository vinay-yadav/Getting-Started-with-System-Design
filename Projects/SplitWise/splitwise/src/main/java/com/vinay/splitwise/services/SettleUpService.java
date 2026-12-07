package com.vinay.splitwise.services;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinay.splitwise.models.Expense;
import com.vinay.splitwise.models.ExpenseUser;
import com.vinay.splitwise.models.Group;
import com.vinay.splitwise.models.User;
import com.vinay.splitwise.repositories.ExpenseRepository;
import com.vinay.splitwise.repositories.ExpenseUserRepository;
import com.vinay.splitwise.repositories.GroupRespository;
import com.vinay.splitwise.repositories.UserRepository;
import com.vinay.splitwise.stratergies.SettleUpStratergy;

@Service 
public class SettleUpService {
    private GroupRespository groupRespository;
    private ExpenseRepository expenseRepository;
    private SettleUpStratergy settleUpStratergy;
    private UserRepository userRepository;
    private ExpenseUserRepository expenseUserRepository;

    @Autowired 
    public SettleUpService(
        GroupRespository groupRespository,
        ExpenseRepository expenseRepository,
        SettleUpStratergy settleUpStratergy,
        UserRepository userRepository,
        ExpenseUserRepository expenseUserRepository
    ) {
        this.groupRespository = groupRespository;
        this.expenseRepository = expenseRepository;
        this.settleUpStratergy = settleUpStratergy;
        this.userRepository = userRepository;
        this.expenseUserRepository = expenseUserRepository;
    }

    private List<Expense> settleUpUser(Long userId) {
        // 1. Validate the User
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            throw new RuntimeException("User doesn't exist!");
        }

        User user = userOptional.get();

        // 2. Getting all the expenses related to the User
        List<ExpenseUser> expenseUsers = expenseUserRepository.findByUser(user);

        // 3. Iterate through all the expenses to find who owes what
        Set<Expense> expenseSet = new HashSet<>();

        for (ExpenseUser expenseUser: expenseUsers) {
            expenseSet.add(expenseUser.getExpense());
        }

        // 4. Find the transactoins to be done
        List<Expense> transactions = settleUpStratergy.settleUp(expenseSet.stream().toList());

        // 5. Return teansactions
        return transactions;
    }

    private List<Expense> settleUpGroup(Long groupId) {
        // 1. Validate the group
        Optional<Group> groupOptional = groupRespository.findById(groupId);
        if (groupOptional.isEmpty()) {
            throw new RuntimeException("Group doesn't exist!");
        }

        Group group = groupOptional.get();

        // 2. Extract out all the espenses
        List<Expense> expenses = expenseRepository.findAllByGroup(group);

        // 3. Iterate through all the expenses to find out who owes what
        // 4. Find the transactions to be done
        List<Expense> transactions = settleUpStratergy.settleUp(expenses);
        
        // 5. Return transactions
        return transactions;
    }
}

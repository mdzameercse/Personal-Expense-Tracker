package com.zameer.PersonalExpenseTracker.Service;

import com.zameer.PersonalExpenseTracker.Model.Expense;
import com.zameer.PersonalExpenseTracker.Model.User;
import com.zameer.PersonalExpenseTracker.Repository.ExpenseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {
    @Autowired
    ExpenseRepo expenseRepo;

    public List<Expense> ExpenseByUser(User user) {
        return expenseRepo.findByUser(user);
    }

    public void AddExpensive(Expense expense) {
        expenseRepo.save(expense);
    }

    public List<Expense> findByUser(User user) {
        return expenseRepo.findByUser(user);
    }

    public List<Expense> FilterByCategory(String category) {
        return expenseRepo.findByCategory(category);
    }
}

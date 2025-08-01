package com.zameer.PersonalExpenseTracker.Repository;

import com.zameer.PersonalExpenseTracker.Model.Expense;
import com.zameer.PersonalExpenseTracker.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepo extends JpaRepository<Expense, Integer> {
    List<Expense> findByUser(User user);

    List<Expense> findByCategory(String category);
}

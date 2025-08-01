package com.zameer.PersonalExpenseTracker.Repository;

import com.zameer.PersonalExpenseTracker.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {
    User findByUsername(String username);
}

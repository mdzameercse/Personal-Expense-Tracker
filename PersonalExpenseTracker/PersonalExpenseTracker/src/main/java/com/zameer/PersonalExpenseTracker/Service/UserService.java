package com.zameer.PersonalExpenseTracker.Service;

import com.zameer.PersonalExpenseTracker.Config.SecurityConfig;
import com.zameer.PersonalExpenseTracker.Model.User;
import com.zameer.PersonalExpenseTracker.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;
    @Autowired
    SecurityConfig securityConfig;
    public void registerUser(User user) {
        user.setPassword(securityConfig.passwordEncoder().encode(user.getPassword()));
        userRepo.save(user);
    }
}

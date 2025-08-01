package com.zameer.PersonalExpenseTracker.Controller;

import com.zameer.PersonalExpenseTracker.Model.User;
import com.zameer.PersonalExpenseTracker.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("user")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("reg")
    public String registerUser(@RequestBody User user) {
        userService.registerUser(user);
        System.out.println(user.getUsername());
        System.out.println(user.getPassword());
        return "Done";
    }
}

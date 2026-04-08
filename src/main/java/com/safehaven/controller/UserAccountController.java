package com.safehaven.controller;

import com.safehaven.model.UserAccount;
import com.safehaven.service.UserAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:2222") // Updated to match your Vite port
public class UserAccountController {

    @Autowired
    private UserAccountService userService;

    @PostMapping("/register")
    public UserAccount register(@RequestBody UserAccount user) {
        System.out.println("DEBUG: Received Name = " + user.getName());
        return userService.registerUser(user);
    }

    @GetMapping("/role/{role}")
    public List<UserAccount> getByRole(@PathVariable String role) {
        return userService.getUsersByRole(role);
    }
}
package com.safehaven.service;

import com.safehaven.model.UserAccount;
import com.safehaven.repository.UserAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserAccountService {
    @Autowired
    private UserAccountRepository userRepo;

    public UserAccount registerUser(UserAccount user) {
        // Add a check to prevent 500 errors if data is missing
        if (user == null) {
            throw new RuntimeException("User data is missing");
        }
        return userRepo.save(user);
    }
}
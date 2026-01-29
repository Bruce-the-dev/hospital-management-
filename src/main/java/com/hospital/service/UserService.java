package com.hospital.service;

import com.hospital.exception.ResourceNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.hospital.model.User;
import com.hospital.model.dto.userInput;
import com.hospital.repository.UserRepo;

import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {
    
    private final UserRepo userRepo;
    private final BCryptPasswordEncoder passwordEncoder;

    public User registerUser(userInput userInput) {
       User user = mapToUser(userInput);

        User user1 = userRepo.addUser(user);
        if (user1==null){
            throw new ResourceNotFoundException("User not found");
        }
        return user;
    }

    // Authenticate user (Login)
    public boolean authenticateUser(String username, String password) {
    
        User user = userRepo.getUserByUsername(username);

        return user != null && passwordEncoder.matches(password, user.getPassword()); // User authenticated
// Authentication failed
    }

    // Update user details
    public void updateUser(int userId, userInput input) {
        userRepo.updateUser(userId,input);
    }

    public void deleteUser(int userId) {
        userRepo.deleteUser(userId);
    }


    public  User mapToUser(userInput input) {
        if (input == null) {
            return null; // Handle case when input is null
        }

        User user = new User();
        String hashedPassword = passwordEncoder.encode(input.getPassword());

        // Mapping fields from userInput to User
        user.setUserName(input.getUserName());
        user.setFullName(input.getFullName());
        user.setPassword(hashedPassword);
        user.setRole(input.getRole());
        return user;
    }

}


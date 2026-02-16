package com.hospital.service;

import com.hospital.exception.ResourceNotFoundException;
import com.hospital.model.dto.userUpdate;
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
    public String authenticateUser(String username, String password) {
    
        User user = userRepo.getUserByUsername(username);

        if(user != null && passwordEncoder.matches(password, user.getPassword())){
            return "User successfully authenticated";
        } // User authenticated

return "User not found"; //user not authenticated
    }

    // Update user details
    public User updateUser(int userId, userUpdate update) {
        User user=userRepo.updateUser(userId,update);
        if(user==null) {
            throw new ResourceNotFoundException("User not Updated");
        }
        return user;
    }
    // Update user Password
    public int updatePassword(int userId, String newPassword) {
        String hashedPassword = passwordEncoder.encode(newPassword);
        int output= userRepo.updateUserPassword(userId,hashedPassword);
        if (output > 0) {
            return output;
        }
        throw new ResourceNotFoundException("Password not updated");}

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


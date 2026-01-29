package com.hospital.controller;

import com.hospital.model.User;
import com.hospital.model.dto.userInput;
import com.hospital.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Register a new user
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody userInput userInput) {
        return ResponseEntity.ok(userService.registerUser(userInput));
    }

    // Authenticate user (Login)
    @PostMapping("/login")
    public boolean authenticateUser(@RequestParam String username, @RequestParam String password) {
        return userService.authenticateUser(username, password);
    }

    // Update user details
    @PutMapping("/{userId}")
    public void updateUser(@PathVariable int userId, @RequestBody userInput userInput) {
        // You'd probably want to ensure that the `userInput` includes the userId
        
        userService.updateUser(userId,userInput);
    }

    // Deactivate a user
    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable int userId) {
        userService.deleteUser(userId);
    }
}

package com.hospital.controller;

import com.hospital.model.User;
import com.hospital.model.dto.UserLogin;
import com.hospital.model.dto.userInput;
import com.hospital.model.dto.userUpdate;
import com.hospital.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Management", description = "APIs for managing users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Register a new user
    @Operation(
            summary = "Register a new user",
            description = "Creates a new user in the system"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User registered successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(
            @RequestBody userInput userInput) {
        return ResponseEntity.ok(userService.registerUser(userInput));
    }

    // Authenticate user (Login)
    @Operation(
            summary = "Authenticate user",
            description = "Authenticates a user using username and password"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login successful"),
            @ApiResponse(responseCode = "401", description = "Invalid credentials")
    })
    @PostMapping("/login")
    public ResponseEntity<String> authenticateUser(@RequestBody UserLogin login) {
        return ResponseEntity.ok(
                userService.authenticateUser(login.getUserName(), login.getPassword())
        );
    }

    // Update user details
    @Operation(
            summary = "Update user details",
            description = "Updates user information based on user ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User updated successfully"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    @PutMapping("/{userId}")
    public ResponseEntity<User> updateUser(
            @Parameter(description = "ID of the user to update", example = "1")
            @PathVariable int userId,

            @RequestBody userUpdate update) {

        User user = userService.updateUser(userId, update);
        return ResponseEntity.ok(user);
    }

    // Change password
    @Operation(
            summary = "Change user password",
            description = "Updates the password of an existing user"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Password changed successfully"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    @PutMapping("/ChangePassword/{userId}")
    public ResponseEntity<String> changePassword(
            @Parameter(description = "ID of the user", example = "1")
            @PathVariable int userId,

            @Parameter(description = "New password", example = "newPassword123")
            @RequestBody String newPassword) {

        int output= userService.updatePassword(userId, newPassword);
        if (output>0) return ResponseEntity.ok("Password changed");
        return ResponseEntity.badRequest().build();
    }

    // Deactivate a user
    @Operation(
            summary = "Delete a user",
            description = "Deletes (deactivates) a user by ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "User deleted successfully"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    @DeleteMapping("/{userId}")
    public void deleteUser(
            @Parameter(description = "ID of the user to delete", example = "1")
            @PathVariable int userId) {

        userService.deleteUser(userId);
    }
}

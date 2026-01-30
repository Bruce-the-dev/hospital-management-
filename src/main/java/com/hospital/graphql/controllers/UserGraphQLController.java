package com.hospital.graphql.controllers;

import com.hospital.model.User;
import com.hospital.model.dto.UserLogin;
import com.hospital.model.dto.userInput;
import com.hospital.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class UserGraphQLController {

    @Autowired
    private UserService userService;


    @QueryMapping
    public String login(
            @Argument UserLogin user
            ) {

        return userService.authenticateUser(user.getUserName(), user.getPassword());
    }


    @MutationMapping
    public User registerUser(@Argument userInput input) {
        return userService.registerUser(input);
    }

    @MutationMapping
    public User updateUser(
            @Argument int userId,
            @Argument("input") userInput input) {

        return userService.updateUser(userId, input);
    }

    @MutationMapping
    public String changePassword(
            @Argument int userId,
            @Argument String newPassword) {

        userService.updatePassword(userId, newPassword);
        return "Password changed";
    }

    @MutationMapping
    public Boolean deleteUser(@Argument int userId) {
        userService.deleteUser(userId);
        return true;
    }
}


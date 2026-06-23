package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import java.util.List;
import java.util.Optional;

public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public List<User> listUsers() {
        return userService.findAll();
    }

    public Optional<User> getUser(long id) {
        return userService.findById(id);
    }

    public User createUser(User user) {
        return userService.create(user);
    }
}
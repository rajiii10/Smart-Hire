package com.Project.Smart.Hire.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Project.Smart.Hire.entity.User;
import com.Project.Smart.Hire.service.UserService;

@RestController
@RequestMapping("/admin")
public class UserController {

    @Autowired
    private UserService userService;

    // Create User
    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    // Get all Users
    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    // Update User
    @PutMapping("/users/{id}")
    public User updateUser(@PathVariable int id,
                           @RequestBody User user) {
        return userService.updateUser(id, user);
    }

}
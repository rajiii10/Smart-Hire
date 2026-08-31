package com.Project.Smart.Hire.controller;

import com.Project.Smart.Hire.Exception.UserNotFoundException;
import com.Project.Smart.Hire.dto.LoginRequest;
import com.Project.Smart.Hire.entity.User;
import com.Project.Smart.Hire.Security.jwtUtil;
import com.Project.Smart.Hire.service.UserService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private jwtUtil jwtUtil;

    // Register API
    @PostMapping("/register")
    public User register(@Valid @RequestBody User user) {
        return userService.register(user);
    }

    // Login API
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User dbUser = userService.findByEmail(request.getEmail());

        if( dbUser == null ){
            throw new UserNotFoundException("user is not found !!");
        }
        return jwtUtil.generateToken(
                dbUser.getEmail(),
                dbUser.getRole().getRoleName()
        );
    }
}
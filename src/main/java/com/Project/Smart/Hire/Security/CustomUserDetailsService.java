package com.Project.Smart.Hire.Security;

import com.Project.Smart.Hire.entity.User;
import com.Project.Smart.Hire.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository repo;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        System.out.println("LOGIN EMAIL: " + username);

        User user = repo.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        System.out.println("DB PASSWORD: " + user.getPassword());

        String role = "USER"; // default role

        if (user.getRole() != null && user.getRole().getRoleName() != null) {
            role = user.getRole().getRoleName();
            System.out.println("DB ROLE: " + user.getRole().getRoleName());
        } else {
            System.out.println("DB ROLE: NULL → using default USER");
        }

        System.out.println("SPRING ROLE: ROLE_" + role);

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .authorities("ROLE_" + role)
                .build();
    }
}
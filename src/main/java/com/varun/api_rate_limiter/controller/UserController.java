package com.varun.api_rate_limiter.controller;

import com.varun.api_rate_limiter.model.User;
import com.varun.api_rate_limiter.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {

        String apiKey = UUID.randomUUID().toString();
        user.setApiKey(apiKey);

        return userRepository.save(user);
    }
}
package com.varun.api_rate_limiter.controller;

import com.varun.api_rate_limiter.service.RateLimitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private RateLimitService rateLimitService;

    @GetMapping("/data")
    public Object getData(@RequestHeader("API_KEY") String apiKey) {

        boolean allowed = rateLimitService.allowRequest(apiKey, "/data");

        if (!allowed) {
            return "Rate limit exceeded. Try again later.";
        }

        return "API request successful!";
    }
}
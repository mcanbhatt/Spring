package com.example.web.jpa.webapplication.security;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        // Normally authenticate via AuthenticationManager

        return JwtUtil.generateToken(username);
    }
}
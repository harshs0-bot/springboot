package com.example.java55_ExtendedTodo.controller;

import com.example.java55_ExtendedTodo.service.JwtService;
import com.example.java55_ExtendedTodo.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UserService userService;

    public AuthController(AuthenticationManager authManager, JwtService jwtService, UserService userService) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.userService = userService;
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        // ✅ Generate JWT token
        return jwtService.generateToken(username);
    }

    @PostMapping("/register")
    public String register(@RequestParam String username, @RequestParam String password) {
        userService.saveUser(username, password);
        return "User registered successfully ✅";
    }
}

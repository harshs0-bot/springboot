package com.example.java51_JWT.controller;

import com.example.java51_JWT.entity.AppUser;
import com.example.java51_JWT.repository.UserRepository;
import com.example.java51_JWT.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    @PostMapping("/register")
    public String register(@RequestParam String username, @RequestParam String password) {
        AppUser user = new AppUser();
        user.setUsername(username);
        user.setPassword(encoder.encode(password));
        user.setRoles(Set.of("ROLE_USER"));
        repo.save(user);
        return "User Registered!";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {

        var user = repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        System.out.println("RAW: " + password);
        System.out.println("DB : " + user.getPassword());
        System.out.println("MATCH: " + encoder.matches(password, user.getPassword()));

        if (!encoder.matches(password, user.getPassword())) {
            return "Invalid Credentials ❌";
        }

        return jwtService.generateToken(user.getUsername(), user.getRoles());
    }


}


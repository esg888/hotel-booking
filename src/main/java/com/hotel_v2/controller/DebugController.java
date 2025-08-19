package com.hotel_v2.controller;

import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.repo.UserJPA;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/debug")
public class DebugController {

    private final PasswordEncoder passwordEncoder;
    private final UserJPA userRepoJpa;

    public DebugController(PasswordEncoder passwordEncoder, UserJPA userRepoJpa) {
        this.passwordEncoder = passwordEncoder;
        this.userRepoJpa = userRepoJpa;
    }

    @GetMapping("/check-password")
    public String checkPassword(@RequestParam String username, @RequestParam String password) {
        UserEntity user = userRepoJpa.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean matches = passwordEncoder.matches(password, user.getPassword());
        return "Password matches: " + matches;
    }
}
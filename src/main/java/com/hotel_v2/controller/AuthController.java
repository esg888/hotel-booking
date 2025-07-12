package com.hotel_v2.controller;

import com.hotel_v2.dtoWeb.UserRequestDto;
import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {


    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserEntity> register(@RequestBody UserRequestDto dto) {
        return ResponseEntity.ok(userService.registerUser(dto));
    }
}

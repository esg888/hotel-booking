package com.hotel_v2.controller;

import com.hotel_v2.dtoWeb.UserRequest;
import com.hotel_v2.dtoWeb.UserResponse;
import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.mapper.UserMapper;
import com.hotel_v2.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reg")
@RequiredArgsConstructor
public class AuthController {

    private final UserMapper userMapper;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> register(@RequestBody UserRequest request) {
        System.out.println("[DEBUG] Registration request: " + request);

        UserEntity userEntity = userMapper.requestToUser(request);
        if (userEntity.getRoles() == null || userEntity.getRoles().isEmpty()) {
            userEntity.setRoles(List.of("USER")); // Дефолтная роль
        }

        UserEntity savedUserEntity = userService.save(userEntity);
        System.out.println("[DEBUG] Saved userEntity roles: " + savedUserEntity.getRoles());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userMapper.userToResponse(savedUserEntity));
    }

}

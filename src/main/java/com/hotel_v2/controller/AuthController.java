package com.hotel_v2.controller;

import com.hotel_v2.dtoWeb.UserRequest;
import com.hotel_v2.dtoWeb.UserResponse;
import com.hotel_v2.entity.RoleType;
import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.entity.UserRoleEntity;
import com.hotel_v2.mapper.UserMapper;
import com.hotel_v2.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final UserMapper userMapper;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;


    @PostMapping("/api/reg")
    public ResponseEntity<UserResponse> register(@RequestBody UserRequest request) {
        UserEntity userEntity = userMapper.requestToUser(request);
        System.out.println("Registration request received: " + request);
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
        UserRoleEntity userRole = UserRoleEntity.builder()
                .role(RoleType.ROLE_USER)
                .user(userEntity)
                .build();
        userEntity.setRoles(List.of(userRole));
        UserEntity savedUserEntity = userService.save(userEntity);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userMapper.userToResponse(savedUserEntity));
    }
}

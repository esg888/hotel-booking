package com.hotel_v2.controller;

import com.hotel_v2.dtoWeb.UserRequestDto;
import com.hotel_v2.dtoWeb.UserResponseDto;
import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {


    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }


    @PutMapping("/update-password/{adminId}")
    public ResponseEntity<Void> updateAdminPassword(
            @PathVariable Long adminId,
            @RequestBody UserRequestDto dto) {
        userService.updateAdminPassword(adminId, dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/create-admin")
    public ResponseEntity<UserResponseDto> createAdmin(@RequestBody UserRequestDto dto) {
        System.out.printf("AdminController AdminController");
        UserEntity admin = userService.createAdmin(dto);
        return ResponseEntity.ok(userService.toResponseDto(admin));
    }
}
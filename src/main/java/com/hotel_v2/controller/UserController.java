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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserMapper userMapper;
    private final UserService userService;



//    @GetMapping
//    @PreAuthorize("hasRole('ROLE_ADMIN')")
//    public ResponseEntity<UserListResponse> findAll(@Valid PageFilter pageFilter){
//        List<UserEntity> userEntities = userService.findAll(pageFilter);
//        return ResponseEntity.ok(userMapper.userListResponseList(userEntities));
//    }


    @GetMapping("/{id}")
  //  @CheckUserAccess
   // @PreAuthorize("hasAnyRole('ROLE_USER', 'ROLE_MODERATOR', 'ROLE_ADMIN')")
    public ResponseEntity <UserResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(userMapper.userToResponse(userService.findById(id)));
    }


    @PutMapping("/{id}")
    // @CheckUserAccess
   // @PreAuthorize("hasAnyRole('USER', 'MODERATOR', 'ADMIN')")
    public ResponseEntity<UserResponse> update(@PathVariable("id") Long id,
                                               @RequestBody UserRequest request) {
        UserEntity existingUserEntity = userService.findById(id);
        userMapper.updateUserFromRequest(request, existingUserEntity);
        UserEntity updatedUserEntity = userService.update(existingUserEntity);
        return ResponseEntity.ok(userMapper.userToResponse(updatedUserEntity));
    }

    @DeleteMapping("/{id}")
   // @CheckUserAccess
  //  @PreAuthorize("hasAnyRole('USER', 'MODERATOR', 'ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

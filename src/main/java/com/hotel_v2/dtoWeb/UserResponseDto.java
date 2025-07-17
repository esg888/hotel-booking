package com.hotel_v2.dtoWeb;

import com.hotel_v2.entity.UserEntity;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {
  private Long id;
    private String username;
    private String email;
    private UserEntity.Role role;
}

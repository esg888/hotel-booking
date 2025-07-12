package com.hotel_v2.dtoWeb;

import com.hotel_v2.entity.UserEntity;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {
    private String username;
    private String password;
    private String email;
    private UserEntity.Role role;
}

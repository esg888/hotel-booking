package com.hotel_v2.dtoWeb;

import com.hotel_v2.entity.RoleType;
import com.hotel_v2.entity.UserEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {
    @NotBlank(message = "Имя должно быть заполнено!")
    @Size(min = 3, max = 30, message = "Имя не может быть меньше {min} и больше {max}!")
    private String name;

    @NotNull(message = "UserRequest Пароль обязателен!")
    @NotBlank(message = "UserRequest Пароль не может быть пустым!")
    private String password;

    private List<RoleType> roles;

    private String email;


}

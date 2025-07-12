package com.hotel_v2.mapper;

import com.hotel_v2.dtoWeb.UserRequestDto;
import com.hotel_v2.dtoWeb.UserResponseDto;
import com.hotel_v2.entity.UserEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface UserMapper {

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", ignore = true) // Игнорируем id при создании
    @Mapping(target = "password", ignore = true) // Пароль шифруется вручную
    UserEntity toEntity(UserRequestDto dto);

    // Сущность в DTO
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id") // Явно маппим id
    @Mapping(target = "username", source = "username")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "role", source = "role")
    UserResponseDto toResponseDto(UserEntity entity);

    // Список сущностей в список DTO
    List<UserResponseDto> toResponseDtos(List<UserEntity> entities);
}
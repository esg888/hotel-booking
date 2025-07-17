package com.hotel_v2.mapper;

import com.hotel_v2.dtoWeb.UserRequestDto;
import com.hotel_v2.dtoWeb.UserResponseDto;
import com.hotel_v2.entity.UserEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "password", source = "password")
    UserEntity RequestToEntity(UserRequestDto dto);



    UserResponseDto toResponseDto(UserEntity entity);


    List<UserResponseDto> toResponseDtos(List<UserEntity> entities);

    // Добавляем метод для обновления полей
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(UserRequestDto dto, @MappingTarget UserEntity entity);
}
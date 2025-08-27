package com.hotel_v2.mapper;

import com.hotel_v2.dtoWeb.UserListResponse;
import com.hotel_v2.dtoWeb.UserRequest;
import com.hotel_v2.dtoWeb.UserResponse;
import com.hotel_v2.entity.RoleType;
import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.entity.UserRoleEntity;
import org.mapstruct.*;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "roles", ignore = true) // Игнорируем при преобразовании request->entity
    UserEntity requestToUser(UserRequest request);

    @Mapping(target = "roles", source = "roles", qualifiedByName = "mapRolesToRoleTypes")
    UserResponse userToResponse(UserEntity user);

    @Named("mapRolesToRoleTypes")
    default List<RoleType> mapRolesToRoleTypes(List<UserRoleEntity> roles) {
        return roles.stream()
                .map(UserRoleEntity::getRole)
                .collect(Collectors.toList());
    }

}
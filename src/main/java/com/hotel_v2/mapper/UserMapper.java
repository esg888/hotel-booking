package com.hotel_v2.mapper;

import com.hotel_v2.dtoWeb.UserListResponse;
import com.hotel_v2.dtoWeb.UserRequest;
import com.hotel_v2.dtoWeb.UserResponse;
import com.hotel_v2.entity.UserEntity;
import org.mapstruct.*;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "password", source = "password") // Явный маппинг пароля
    UserEntity requestToUser(UserRequest request);

    void updateUserFromRequest(UserRequest request, @MappingTarget UserEntity userEntity);

    UserResponse userToResponse(UserEntity userEntity);

    default UserListResponse userListResponseList(List<UserEntity> userEntities) {
        UserListResponse response = new UserListResponse();
        response.setUsers(userEntities.stream()
                .map(this::userToResponse)
                .collect(Collectors.toList())
        );
        return response;
    }

}
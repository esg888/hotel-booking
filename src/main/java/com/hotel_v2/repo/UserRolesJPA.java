package com.hotel_v2.repo;

import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.entity.UserRoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRolesJPA extends JpaRepository<UserRoleEntity, Integer> {
    List<UserRoleEntity> findByUser(UserEntity userEntity);
    void deleteAllByUser(UserEntity userEntity);
}

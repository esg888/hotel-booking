package com.hotel_v2.repo;

import com.hotel_v2.entity.UserEntity;

import java.util.List;

public interface UserRepo {


    UserEntity findById(Integer id);
    UserEntity save (UserEntity userEntity);
    UserEntity update (UserEntity userEntity);
    void delete (Integer id);

    UserEntity findByUsername(String username);
}

package com.hotel_v2.service;
import com.hotel_v2.DifferentClasses.BeanUtils;
import com.hotel_v2.entity.RoleType;
import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.entity.UserRoleEntity;
import com.hotel_v2.repo.UserJPA;
import com.hotel_v2.repo.UserRolesJPA;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.List;

@Service
//@RequiredArgsConstructor
public class UserService  {

    @Autowired
    private  UserJPA userJPA;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRolesJPA userRolesJPA;

      public UserEntity save(UserEntity userEntity) {
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
        UserEntity savedUserEntity = userJPA.save(userEntity);
        userEntity.getRoles().forEach(roleStr -> {
            UserRoleEntity userRole = new UserRoleEntity();
            userRole.setUser(savedUserEntity);
            userRole.setRole(RoleType.valueOf(roleStr));
            userRolesJPA.save(userRole);
        });

        return savedUserEntity;
    }


    public List <UserEntity> findAll(){
       return userJPA.findAll();

    }

    public UserEntity findById(Long id) {
        return userJPA.findById(id).orElseThrow(() ->
                new EntityNotFoundException(MessageFormat.format("ID {0} не найден", id)));
    }


    public UserEntity update(UserEntity userEntity) {
        UserEntity eUserEntity = findById(userEntity.getId());
        BeanUtils.copyNonNullProperties(userEntity, eUserEntity);
        return userJPA.save(eUserEntity);
    }


    public void delete(Long id) { userJPA.deleteById(id);

    }

    public UserEntity findByUsername(String username) {
        return userJPA.findByName(username);
    }
}
package com.hotel_v2.service;

import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.entity.UserRoleEntity;
import com.hotel_v2.repo.UserJPA;
import com.hotel_v2.repo.UserRolesJPA;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService{
    private final UserJPA userJpa;
    private final UserRolesJPA userRolesJPA;

    @Override
    public UserDetails loadUserByUsername(String username) {
        UserEntity userEntity = userJpa.findByName(username);
        if (userEntity == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        List<UserRoleEntity> roles = userRolesJPA.findByUser(userEntity);

        List<SimpleGrantedAuthority> authorities = roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getRole().name()))
                .collect(Collectors.toList());

        return new org.springframework.security.core.userdetails.User(
                userEntity.getName(),
                userEntity.getPassword(),
                authorities
        );
    }
}
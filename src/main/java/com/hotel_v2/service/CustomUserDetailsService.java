package com.hotel_v2.service;

import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.repo.UserJPA;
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
public class CustomUserDetailsService implements UserDetailsService {
    private final UserJPA userJpa;

    @Override
    public UserDetails loadUserByUsername(String username) {
        UserEntity userEntity = userJpa.findByName(username);
        if (userEntity == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        // Получаем роли из связанной сущности UserRoleEntity
        List<SimpleGrantedAuthority> authorities = userEntity.getRoles().stream()
                .map(userRole -> new SimpleGrantedAuthority(userRole.getRole().name())) // Обращаемся к полю role
                .collect(Collectors.toList());

        return new org.springframework.security.core.userdetails.User(
                userEntity.getName(),
                userEntity.getPassword(),
                authorities
        );
    }
}

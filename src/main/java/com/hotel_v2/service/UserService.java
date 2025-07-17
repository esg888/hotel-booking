package com.hotel_v2.service;

import com.hotel_v2.dtoWeb.UserRequestDto;
import com.hotel_v2.dtoWeb.UserResponseDto;
import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.events.KafkaProducerService;
import com.hotel_v2.mapper.UserMapper;
import com.hotel_v2.repo.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final KafkaProducerService kafkaProducer;
    private final UserMapper userMapper;

    public boolean adminExists() {
        return userRepository.findByUsername("admin").isPresent();
    }


    public UserEntity createAdmin(UserRequestDto dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        UserEntity admin = userMapper.RequestToEntity(dto);
        admin.setPassword(passwordEncoder.encode(dto.getPassword())); // Кодирование здесь
        admin.setRole(UserEntity.Role.ADMIN);

        UserEntity savedAdmin = userRepository.save(admin);
        System.out.println("Admin created with encoded password: " + savedAdmin.getPassword());
        return savedAdmin;
    }

      public void updateAdminPassword(Long adminId, UserRequestDto dto) {
        UserEntity admin = userRepository.findById(adminId)
                .orElseThrow(() -> new EntityNotFoundException("Admin not found"));

        admin.setPassword(passwordEncoder.encode(dto.getPassword())); // Кодирование нового пароля
        userRepository.save(admin);
        System.out.println("Admin password updated with encoded password: " + admin.getPassword());
    }

    public UserResponseDto toResponseDto(UserEntity user) {
        return userMapper.toResponseDto(user);
    }

    //методы н трогать
    public UserEntity registerUser(UserRequestDto dto) {
        // Явная проверка обязательных полей
        if (dto.getUsername() == null || dto.getUsername().isBlank()) {
            throw new IllegalArgumentException("Username is required");
        }
        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new IllegalArgumentException("Password is required");
        }

        // Проверка уникальности
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        UserEntity entity = userMapper.RequestToEntity(dto);
        System.out.println("After mapping - Username: " + entity.getUsername() + ", Email: " + entity.getEmail());

        entity.setPassword(passwordEncoder.encode(dto.getPassword()));

        // Устанавливаем роль, если она передана, иначе по умолчанию USER
        if (dto.getRole() != null) {
            entity.setRole(dto.getRole());
        } else {
            entity.setRole(UserEntity.Role.USER);
        }

        System.out.println("Before save - Username: " + entity.getUsername() + ", Email: " + entity.getEmail());
        UserEntity savedUser = userRepository.save(entity);
        kafkaProducer.sendUserRegistrationEvent(savedUser.getId());
        return savedUser;
    }

    public UserResponseDto getUserByUsername(String username) {
        return userMapper.toResponseDto(
                userRepository.findByUsername(username)
                        .orElseThrow(() -> new RuntimeException("Пользователь не найден"))
        );
    }

    public UserResponseDto getUserById(Long id) {
        return userMapper.toResponseDto(
                userRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Пользователь не найден"))
        );
    }

    public UserResponseDto updateUser(Long id, UserRequestDto dto) {
        UserEntity existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        if (userRepository.existsByUsernameAndIdNot(dto.getUsername(), id)) {
            throw new RuntimeException("Username уже занят");
        }
        if (userRepository.existsByEmailAndIdNot(dto.getEmail(), id)) {
            throw new RuntimeException("Email уже занят");
        }

        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            existing.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        existing.setUsername(dto.getUsername());
        existing.setEmail(dto.getEmail());
        existing.setRole(dto.getRole());

        return userMapper.toResponseDto(userRepository.save(existing));
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    public List<UserResponseDto> getAllUsers() {
        return userMapper.toResponseDtos(userRepository.findAll());
    }
}
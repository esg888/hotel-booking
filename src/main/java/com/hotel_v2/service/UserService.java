package com.hotel_v2.service;

import com.hotel_v2.dtoWeb.UserRequestDto;
import com.hotel_v2.dtoWeb.UserResponseDto;
import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.events.KafkaProducerService;
import com.hotel_v2.mapper.UserMapper;
import com.hotel_v2.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Lombok создаст конструктор
    private final KafkaProducerService kafkaProducer;
    private final UserMapper userMapper;


    //методы

    public UserEntity registerUser(UserRequestDto dto) {
        if (userRepository.existsByUsernameOrEmail(dto.getUsername(), dto.getEmail())) {
            throw new RuntimeException("Пользователь с таким именем или email уже существует");
        }
        UserEntity entity = userMapper.toEntity(dto);
        entity.setPassword(passwordEncoder.encode(dto.getPassword()));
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
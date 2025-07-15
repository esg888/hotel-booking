package com.hotel_v2;

import com.hotel_v2.dtoWeb.UserRequestDto;
import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.repo.UserRepository;
import com.hotel_v2.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication(scanBasePackages = "com.hotel_v2")
public class HotelV2Application {

    public static void main(String[] args) {
        SpringApplication.run(HotelV2Application.class, args);
    }

    @Bean
    CommandLineRunner initAdmin(
            UserService userService,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            String adminUsername = "admin";
            String rawPassword = "StrongAdminPass123!";
            String adminEmail = "admin@hotel.com";

            userRepository.findByUsername(adminUsername).ifPresentOrElse(
                    admin -> {
                        System.out.println("Admin exists: " + admin.getUsername());

                        // Проверяем и обновляем пароль через сервис
                        if (!admin.getPassword().startsWith("$2a$")) {
                            System.out.println("WARNING: Admin password is not encoded! Updating...");

                            // Создаем DTO для обновления
                            UserRequestDto updateDto = new UserRequestDto();
                            updateDto.setUsername(adminUsername);
                            updateDto.setPassword(rawPassword); // Сырой пароль
                            updateDto.setEmail(admin.getEmail());

                            // Обновляем через сервис, где пароль будет закодирован
                            userService.updateAdminPassword(admin.getId(), updateDto);
                        }
                    },
                    () -> {
                        System.out.println("Creating new admin user...");
                        UserRequestDto adminDto = new UserRequestDto();
                        adminDto.setUsername(adminUsername);
                        adminDto.setPassword(rawPassword); // Сырой пароль
                        adminDto.setEmail(adminEmail);

                        UserEntity admin = userService.createAdmin(adminDto);
                        System.out.println("Admin created with encoded password: " + admin.getPassword());
                    }
            );
        };
    }
}
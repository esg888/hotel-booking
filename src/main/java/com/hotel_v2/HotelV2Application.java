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
    CommandLineRunner initAdmin(UserService userService, UserRepository userRepository) {
        return args -> {
            String adminUsername = "admin";
            userRepository.findByUsername(adminUsername).ifPresentOrElse(
                    admin -> {
                        System.out.println("Admin exists: " + admin.getUsername());
                                           if (!admin.getPassword().startsWith("$2a$")) {
                            System.out.println("WARNING: Admin password is not encoded!");
                            System.out.println("Updating password...");
                            admin.setPassword(passwordEncoder.encode("StrongAdminPass123!"));
                            userRepository.save(admin);
                        }
                    },
                    () -> {
                        UserRequestDto adminDto = new UserRequestDto();
                        adminDto.setUsername(adminUsername);
                        adminDto.setPassword("StrongAdminPass123!");
                        adminDto.setEmail("admin@hotel.com");

                        UserEntity admin = userService.createAdmin(adminDto);
                        System.out.println("Admin created with password: " + admin.getPassword());
                    }
            );
        };
    }
}

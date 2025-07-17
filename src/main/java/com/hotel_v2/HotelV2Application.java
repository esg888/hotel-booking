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
}
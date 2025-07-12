package com.hotel_v2;

import com.hotel_v2.configuration.SecurityConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@SpringBootApplication(scanBasePackages = "com.hotel_v2")
@Import(SecurityConfig.class)

public class HotelV2Application {
	public static void main(String[] args) {
		SpringApplication.run(HotelV2Application.class, args);
	}
}
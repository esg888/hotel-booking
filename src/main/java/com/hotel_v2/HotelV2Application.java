package com.hotel_v2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.hotel_v2")
public class HotelV2Application {

    public static void main(String[] args) {
        SpringApplication.run(HotelV2Application.class, args);
    }
}
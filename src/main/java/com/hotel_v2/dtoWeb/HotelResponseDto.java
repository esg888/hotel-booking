package com.hotel_v2.dtoWeb;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class HotelResponseDto {
    private Long id; // Добавлено
    private String name;
    private String title;
    private String city;
    private String address;
    private Double distanceFromCenter;
    private Integer rating;
    private Integer numberOfRatings;
}

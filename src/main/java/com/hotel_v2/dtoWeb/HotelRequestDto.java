package com.hotel_v2.dtoWeb;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class HotelRequestDto {
    private String name;
    private String title;
    private String city;
    private String address;
    private Double distanceFromCenter;
}

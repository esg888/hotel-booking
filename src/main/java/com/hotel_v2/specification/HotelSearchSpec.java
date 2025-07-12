package com.hotel_v2.specification;

import lombok.Getter;

@Getter
public class HotelSearchSpec {

    private Long id;
    private String name;
    private String title;
    private String city;
    private String address;
    private Double minDistance;
    private Double maxDistance;
    private Integer minRating;
    private Integer maxRating;
}

package com.hotel_v2.specification;

import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@Getter
public class RoomSearchSpec {
    private Long id;
    private String name;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private Integer maxGuests;
    private Long hotelId;
    private LocalDate checkIn;
    private LocalDate checkOut;

    // Конструктор из Map<String, String> (для обработки параметров запроса)
    public RoomSearchSpec(Map<String, String> params) {
        this.id = params.containsKey("id") ? Long.valueOf(params.get("id")) : null;
        this.name = params.get("name");
        this.minPrice = params.containsKey("minPrice") ? new BigDecimal(params.get("minPrice")) : null;
        this.maxPrice = params.containsKey("maxPrice") ? new BigDecimal(params.get("maxPrice")) : null;
        this.maxGuests = params.containsKey("maxGuests") ? Integer.valueOf(params.get("maxGuests")) : null;
        this.hotelId = params.containsKey("hotelId") ? Long.valueOf(params.get("hotelId")) : null;
        this.checkIn = params.containsKey("checkIn") ? LocalDate.parse(params.get("checkIn")) : null;
        this.checkOut = params.containsKey("checkOut") ? LocalDate.parse(params.get("checkOut")) : null;
    }


}

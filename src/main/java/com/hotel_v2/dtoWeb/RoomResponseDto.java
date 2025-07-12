package com.hotel_v2.dtoWeb;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomResponseDto {
    private Long id;
    private String name;
    private String description;
    private Integer roomNumber;
    private BigDecimal price;
    private Integer maxGuests;
    private List<LocalDate> unavailableDates;
    private HotelResponseDto hotel;

    @Builder
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserRegistrationEvent {
        private Long userId;
        private LocalDateTime timestamp;
    }
}

package com.hotel_v2.dtoWeb;

import lombok.*;
import java.time.LocalDate;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponseDto {
    private Long id;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private RoomResponseDto room;
    private UserResponseDto user;
}
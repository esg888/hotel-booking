package com.hotel_v2.events;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomBookingEvent {
    private Long userId;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private LocalDateTime timestamp;
}

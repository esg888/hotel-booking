package com.hotel_v2.events.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;

//запись и поля для букинга - см. джаваруш!
public record BookingEvent(
        Long userId,
        LocalDate checkIn,
        LocalDate checkOut,
        LocalDateTime timestamp
) {
    public BookingEvent {
        if (checkIn.isAfter(checkOut)) {
            throw new IllegalArgumentException("Дата заезда не может быть позже даты выезда");
        }
        if (userId == null || userId <= 0) {
            throw new IllegalArgumentException("Некорректный userId");
        }
    }

    public int getNights() {
        return checkOut.compareTo(checkIn);
    }
}
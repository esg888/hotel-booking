package com.hotel_v2.events.dto;

import java.time.LocalDateTime;

//запись и поля для юзера
public record UserRegistrationEvent(
        Long userId,
        LocalDateTime timestamp
) {}
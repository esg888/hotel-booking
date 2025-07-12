package com.hotel_v2.dtoWeb;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomRequestDto {
    @NotNull(message = "Название обязательно")
    private String name;

    private String description;

    @NotNull(message = "Номер комнаты обязателен")
    private Integer roomNumber;

    @NotNull(message = "Цена обязательна")
    private BigDecimal price;

    @NotNull(message = "Макс. количество гостей обязательно")
    private Integer maxGuests;

    @NotNull(message = "ID отеля обязательно")
    private Long hotelId;

    private List<LocalDate> unavailableDates;
}
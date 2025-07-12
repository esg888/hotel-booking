package com.hotel_v2.dtoWeb;
import lombok.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestDto {
    @Future(message = "Дата заезда должна быть в будущем")
    private LocalDate checkIn;

    @Future(message = "Дата выезда должна быть в будущем")
    @NotNull(message = "Дата выезда обязательна")
    private LocalDate checkOut;

    @NotNull(message = "ID комнаты обязателен")
    private Long roomId;

    @NotNull(message = "ID пользователя обязателен")
    private Long userId;
}
package com.hotel_v2.controller;

import com.hotel_v2.dtoWeb.BookingRequestDto;
import com.hotel_v2.dtoWeb.BookingResponseDto;
import com.hotel_v2.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    // Бронирование комнаты
    @PostMapping
    public ResponseEntity<BookingResponseDto> createBooking(@RequestBody @Valid BookingRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.bookRoom(dto));
    }

    // Получение всех бронирований
    @GetMapping
    public ResponseEntity<List<BookingResponseDto>> getAllBookings(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(bookingService.getAllBookings(page, size));
    }
}

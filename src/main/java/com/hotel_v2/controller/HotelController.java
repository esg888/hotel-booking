package com.hotel_v2.controller;

import com.hotel_v2.dtoWeb.HotelRequestDto;
import com.hotel_v2.dtoWeb.HotelResponseDto;
import com.hotel_v2.dtoWeb.PagedResponseDto;
import com.hotel_v2.mapper.HotelMapper;
import com.hotel_v2.service.HotelService;
import com.hotel_v2.specification.HotelSearchSpec;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/hotels")
@RequiredArgsConstructor
public class HotelController {
    private final HotelService hotelService;
    private final HotelMapper hotelMapper;

    @GetMapping("/{id}")
    public ResponseEntity<HotelResponseDto> getHotelById(@PathVariable Long id) {
        return ResponseEntity.ok(hotelService.getHotelById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<HotelResponseDto> createHotel(@RequestBody HotelRequestDto dto) {
        return ResponseEntity.ok(hotelService.createHotel(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<HotelResponseDto> updateHotel(@PathVariable Long id, @RequestBody HotelRequestDto dto) {
        return ResponseEntity.ok(hotelService.updateHotel(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteHotel(@PathVariable Long id) {
        hotelService.deleteHotel(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<PagedResponseDto<HotelResponseDto>> getAllHotels(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(hotelService.getAllHotels(page, size));
    }

    @GetMapping("/search")
    public ResponseEntity<PagedResponseDto<HotelResponseDto>> searchHotels(
            @RequestParam Map<String, String> allParams,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        HotelSearchSpec spec = new HotelSearchSpec();
             return ResponseEntity.ok(hotelService.searchHotels(spec, page, size));
    }

    @PostMapping("/{id}/rate")
    public ResponseEntity<Void> rateHotel(@PathVariable Long id, @RequestBody Integer newMark) {
        hotelService.rateHotel(id, newMark);
        return ResponseEntity.ok().build();
    }
}

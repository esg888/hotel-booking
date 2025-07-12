package com.hotel_v2.controller;

import com.hotel_v2.dtoWeb.PagedResponseDto;
import com.hotel_v2.dtoWeb.RoomResponseDto;
import com.hotel_v2.service.RoomService;
import com.hotel_v2.specification.RoomSearchSpec;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.hotel_v2.dtoWeb.RoomRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import java.util.Map;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {

    @Autowired
    private final RoomService roomService;

    // Получение комнаты по ID
    @GetMapping("/{id}")
    public ResponseEntity<RoomResponseDto> getRoom(@PathVariable Long id) {
        return ResponseEntity.ok(roomService.getRoomById(id));
    }

    // Создание комнаты
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RoomResponseDto> createRoom(@RequestBody @Valid RoomRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roomService.createRoom(dto));
    }

    // Обновление комнаты
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RoomResponseDto> updateRoom(@PathVariable Long id, @RequestBody RoomRequestDto dto) {
        return ResponseEntity.ok(roomService.updateRoom(id, dto));
    }

    // Удаление комнаты
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }

    // Фильтрация комнат с пагинацией
    @GetMapping("/search")
    public ResponseEntity<PagedResponseDto<RoomResponseDto>> searchRooms(
            @RequestParam Map<String, String> allParams,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        RoomSearchSpec spec = new RoomSearchSpec(allParams);
        return ResponseEntity.ok(roomService.searchRooms(spec, page, size));
    }
}

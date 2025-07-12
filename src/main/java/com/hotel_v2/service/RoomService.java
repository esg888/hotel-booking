package com.hotel_v2.service;

import com.hotel_v2.dtoWeb.PagedResponseDto;
import com.hotel_v2.dtoWeb.RoomRequestDto;
import com.hotel_v2.dtoWeb.RoomResponseDto;
import com.hotel_v2.entity.Hotel;
import com.hotel_v2.entity.Room;
import com.hotel_v2.mapper.RoomMapper;
import com.hotel_v2.repo.HotelRepository;
import com.hotel_v2.repo.RoomRepository;
import com.hotel_v2.specification.RoomSearchSpec;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import com.hotel_v2.specification.RoomSpecifications;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final RoomMapper roomMapper; // Инжектируем маппер

    public RoomResponseDto createRoom(RoomRequestDto dto) {
        Hotel hotel = hotelRepository.findById(dto.getHotelId())
                .orElseThrow(() -> new RuntimeException("Отель не найден"));

        Room room = Room.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .roomNumber(dto.getRoomNumber())
                .price(dto.getPrice())
                .maxGuests(dto.getMaxGuests())
                .hotel(hotel)
                .unavailableDates(dto.getUnavailableDates()) // Добавьте это, если есть в DTO
                .build();

        Room savedRoom = roomRepository.save(room);
        return roomMapper.toResponseDto(savedRoom);
    }

    public RoomResponseDto getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Комната не найдена"));
        return roomMapper.toResponseDto(room);
    }

    public RoomResponseDto updateRoom(Long id, RoomRequestDto dto) {
        Room existing = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Комната не найдена"));

        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setRoomNumber(dto.getRoomNumber());
        existing.setPrice(dto.getPrice());
        existing.setMaxGuests(dto.getMaxGuests());

        if (dto.getHotelId() != null) {
            Hotel hotel = hotelRepository.findById(dto.getHotelId())
                    .orElseThrow(() -> new RuntimeException("Отель не найден"));
            existing.setHotel(hotel);
        }

        if (dto.getUnavailableDates() != null) {
            existing.setUnavailableDates(dto.getUnavailableDates());
        }

        Room updatedRoom = roomRepository.save(existing);
        return roomMapper.toResponseDto(updatedRoom);
    }

    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }

    public PagedResponseDto<RoomResponseDto> searchRooms(RoomSearchSpec spec, int page, int size) {
        Specification<Room> querySpec = RoomSpecifications.build(spec);
        Page<Room> roomPage = roomRepository.findAll(querySpec, PageRequest.of(page, size));

        List<RoomResponseDto> dtos = roomPage.getContent().stream()
                .map(roomMapper::toResponseDto)
                .collect(Collectors.toList());

        return PagedResponseDto.<RoomResponseDto>builder()
                .content(dtos)
                .totalElements(roomPage.getTotalElements())
                .build();
    }
}
package com.hotel_v2.service;

import com.hotel_v2.dtoWeb.HotelRequestDto;
import com.hotel_v2.dtoWeb.HotelResponseDto;
import com.hotel_v2.dtoWeb.PagedResponseDto;
import com.hotel_v2.entity.Hotel;
import com.hotel_v2.mapper.HotelMapper;
import com.hotel_v2.repo.HotelRepository;
import com.hotel_v2.specification.HotelSearchSpec;
import com.hotel_v2.specification.HotelSpecifications;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService {
    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    public HotelResponseDto getHotelById(Long id) {
        return hotelMapper.toDetailedResponseDto(hotelRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Hotel not found")));
    }

    public HotelResponseDto createHotel(HotelRequestDto dto) {
        Hotel hotel = hotelMapper.toEntity(dto);
        hotel.setRating(0); // Начальный рейтинг
        hotel.setNumberOfRatings(0);
        return hotelMapper.toDetailedResponseDto(hotelRepository.save(hotel));
    }

    public HotelResponseDto updateHotel(Long id, HotelRequestDto dto) {
        Hotel existing = hotelRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Hotel not found"));

        existing.setName(dto.getName());
        existing.setTitle(dto.getTitle());
        existing.setCity(dto.getCity());
        existing.setAddress(dto.getAddress());
        existing.setDistanceFromCenter(dto.getDistanceFromCenter());

        return hotelMapper.toDetailedResponseDto(hotelRepository.save(existing));
    }

    public void deleteHotel(Long id) {
        hotelRepository.deleteById(id);
    }

    public PagedResponseDto<HotelResponseDto> getAllHotels(int page, int size) {
        Page<Hotel> hotelsPage = hotelRepository.findAll(PageRequest.of(page, size));
        List<HotelResponseDto> dtos = hotelsPage.getContent().stream()
                .map(hotelMapper::toDetailedResponseDto)
                .toList();

        return PagedResponseDto.<HotelResponseDto>builder()
                .content(dtos)
                .totalElements(hotelsPage.getTotalElements())
                .build();
    }

    public PagedResponseDto<HotelResponseDto> searchHotels(HotelSearchSpec spec, int page, int size) {
        Specification<Hotel> querySpec = HotelSpecifications.build(spec);
        Page<Hotel> hotelsPage = hotelRepository.findAll(querySpec, PageRequest.of(page, size));

        List<HotelResponseDto> dtos = hotelsPage.getContent().stream()
                .map(hotelMapper::toDetailedResponseDto)
                .toList();

        return PagedResponseDto.<HotelResponseDto>builder()
                .content(dtos)
                .totalElements(hotelsPage.getTotalElements())
                .build();
    }

    public void rateHotel(Long id, Integer newMark) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Hotel not found"));

        int totalRating = hotel.getRating() * hotel.getNumberOfRatings();
        totalRating = totalRating - hotel.getRating() + newMark;
        hotel.setRating(Math.round((float) totalRating / hotel.getNumberOfRatings()));
        hotel.setNumberOfRatings(hotel.getNumberOfRatings() + 1);

        hotelRepository.save(hotel);
    }
}

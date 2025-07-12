package com.hotel_v2.mapper;

import com.hotel_v2.dtoWeb.HotelResponseDto;
import com.hotel_v2.dtoWeb.RoomRequestDto;
import com.hotel_v2.dtoWeb.RoomResponseDto;
import com.hotel_v2.entity.Hotel;
import com.hotel_v2.entity.Room;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring", uses = HotelMapper.class)
public interface RoomMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "unavailableDates", ignore = true)
    @Mapping(target = "hotel", ignore = true) // Игнорируем, так как устанавливаем вручную
    Room toEntity(RoomRequestDto dto);

    @Mapping(target = "hotel", source = "hotel", qualifiedByName = "mapHotelDto")
    RoomResponseDto toResponseDto(Room room);

    @Named("mapHotelDto")
    default HotelResponseDto mapHotelDto(Hotel hotel) {
        if (hotel == null) return null;
        return new HotelMapperImpl().toResponseDto(hotel);
    }

    List<RoomResponseDto> toResponseDtos(List<Room> rooms);
}
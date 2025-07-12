package com.hotel_v2.mapper;
import com.hotel_v2.dtoWeb.HotelRequestDto;
import com.hotel_v2.dtoWeb.HotelResponseDto;
import com.hotel_v2.entity.Hotel;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface HotelMapper {
    // Игнорируем поля, которые нельзя изменить через HTTP
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", ignore = true) // Не маппим id
    @Mapping(target = "rating", ignore = true) // Не маппим рейтинг
    @Mapping(target = "numberOfRatings", ignore = true) // Не маппим число оценок
    Hotel toEntity(HotelRequestDto dto);

    // Маппинг сущности в DTO с деталями
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "title", source = "title")
    @Mapping(target = "city", source = "city")
    @Mapping(target = "address", source = "address")
    @Mapping(target = "distanceFromCenter", source = "distanceFromCenter")
    @Mapping(target = "rating", source = "rating")
    @Mapping(target = "numberOfRatings", source = "numberOfRatings")
    HotelResponseDto toDetailedResponseDto(Hotel hotel);

    default HotelResponseDto toResponseDto(Hotel hotel) {
        return toDetailedResponseDto(hotel);
    }
}
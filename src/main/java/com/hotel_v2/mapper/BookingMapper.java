package com.hotel_v2.mapper;

import com.hotel_v2.dtoWeb.BookingResponseDto;
import com.hotel_v2.dtoWeb.RoomResponseDto;
import com.hotel_v2.dtoWeb.UserResponseDto;
import com.hotel_v2.entity.Booking;
import com.hotel_v2.entity.Room;
import com.hotel_v2.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(
        componentModel = "spring",
        uses = {RoomMapper.class, UserMapper.class}
)
public abstract class BookingMapper {

    @Autowired
    protected RoomMapper roomMapper;

    @Autowired
    protected UserMapper userMapper;

    @Mapping(target = "room", source = "room", qualifiedByName = "mapRoomDto")
    @Mapping(target = "user", source = "userEntity", qualifiedByName = "mapUserDto")
    public abstract BookingResponseDto toResponseDto(Booking booking);

    @Named("mapRoomDto")
    protected RoomResponseDto mapRoomDto(Room room) {
        return roomMapper.toResponseDto(room);
    }

    @Named("mapUserDto")
    protected UserResponseDto mapUserDto(UserEntity user) {
        return userMapper.toResponseDto(user);
    }
}
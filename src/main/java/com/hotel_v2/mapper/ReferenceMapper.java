package com.hotel_v2.mapper;

import com.hotel_v2.entity.Room;
import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.repo.RoomRepository;
import com.hotel_v2.repo.UserJPA;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ReferenceMapper {

    private final RoomRepository roomRepository;
    private final UserJPA userRepoJpa;

    @Autowired
    public ReferenceMapper(RoomRepository roomRepository, UserJPA userRepoJpa) {
        this.roomRepository = roomRepository;
        this.userRepoJpa = userRepoJpa;
    }


    public Room mapRoomIdToRoom(Long roomId) {
        return roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found with id: " + roomId));
    }

    public UserEntity mapUserIdToUserEntity(Long userId) {
        return userRepoJpa.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));
    }
}
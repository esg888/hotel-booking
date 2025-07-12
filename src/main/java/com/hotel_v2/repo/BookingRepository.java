package com.hotel_v2.repo;

import com.hotel_v2.entity.Booking;
import com.hotel_v2.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    boolean existsByRoomAndCheckInBeforeAndCheckOutAfter(Room room, LocalDate checkOut, LocalDate checkIn);
}
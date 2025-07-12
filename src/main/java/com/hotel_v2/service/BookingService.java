package com.hotel_v2.service;

import com.hotel_v2.dtoWeb.BookingRequestDto;
import com.hotel_v2.dtoWeb.BookingResponseDto;
import com.hotel_v2.entity.Booking;
import com.hotel_v2.entity.Room;
import com.hotel_v2.entity.UserEntity;
import com.hotel_v2.events.KafkaProducerService;
import com.hotel_v2.mapper.BookingMapper;
import com.hotel_v2.repo.BookingRepository;
import com.hotel_v2.repo.RoomRepository;
import com.hotel_v2.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final KafkaProducerService kafkaProducer;
    private final BookingMapper bookingMapper; // Инжектируем маппер

    public BookingResponseDto bookRoom(BookingRequestDto dto) {
        Room room = roomRepository.findById(dto.getRoomId())
                .orElseThrow(() -> new RuntimeException("Комната не найдена"));
        UserEntity user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        // Проверка доступности
        if (isRoomUnavailable(room, dto.getCheckIn(), dto.getCheckOut())) {
            throw new RuntimeException("Комната недоступна в указанные даты");
        }

        Booking booking = Booking.builder()
                .checkIn(dto.getCheckIn())
                .checkOut(dto.getCheckOut())
                .room(room)
                .userEntity(user)
                .build();

        Booking savedBooking = bookingRepository.save(booking);
        // Отправка события в Kafka
        kafkaProducer.sendBookingEvent(dto.getUserId(), dto.getCheckIn(), dto.getCheckOut());

        // Используем инжектированный маппер
        return bookingMapper.toResponseDto(savedBooking);
    }

    // Получение всех бронирований с пагинацией
    public List<BookingResponseDto> getAllBookings(int page, int size) {
        Page<Booking> bookings = bookingRepository.findAll(PageRequest.of(page, size));
        return bookings.getContent().stream()
                .map(bookingMapper::toResponseDto) // Используем ссылку на метод маппера
                .collect(Collectors.toList());
    }

    // Проверка доступности комнаты
    private boolean isRoomUnavailable(Room room, LocalDate checkIn, LocalDate checkOut) {
        return bookingRepository.existsByRoomAndCheckInBeforeAndCheckOutAfter(room, checkOut, checkIn);
    }
}
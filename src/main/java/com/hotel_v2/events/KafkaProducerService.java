package com.hotel_v2.events;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class KafkaProducerService {
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

      public void sendUserRegistrationEvent(Long userId) {
        String event = String.format("{\"userId\": %d, \"timestamp\": \"%s\"}",
                userId, LocalDateTime.now());
        kafkaTemplate.send("user-registration", event);
    }

    public void sendBookingEvent(Long userId, LocalDate checkIn, LocalDate checkOut) {
        String event = String.format("{\"userId\": %d, \"checkIn\": \"%s\", \"checkOut\": \"%s\", \"timestamp\": \"%s\"}",
                userId, checkIn, checkOut, LocalDateTime.now());
        kafkaTemplate.send("room-booking", event);
    }
}
package com.hotel_v2.events;
import com.hotel_v2.events.dto.BookingEvent;
import com.hotel_v2.events.dto.UserRegistrationEvent;
import com.hotel_v2.entity.StatisticsDocument;
import com.hotel_v2.repo.StatisticsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaConsumerService {
    private final StatisticsRepository statisticsRepository;

    @KafkaListener(topics = "user-registration")
    public void consumeUserRegistration(UserRegistrationEvent event) {
        try {
            StatisticsDocument doc = new StatisticsDocument();
            doc.setEventType("registration");
            doc.setTimestamp(event.timestamp());
            doc.setData(Map.of("userId", event.userId()));

            statisticsRepository.save(doc);
        } catch (Exception e) {
            log.error("Ошибка обработки регистрации", e);
        }
    }

    @KafkaListener(topics = "room-booking")
    public void consumeBookingEvent(BookingEvent event) {
        try {
            StatisticsDocument doc = new StatisticsDocument();
            doc.setEventType("booking");
            doc.setTimestamp(event.timestamp());
            doc.setData(Map.of(
                    "userId", event.userId(),
                    "checkIn", event.checkIn().toString(),
                    "checkOut", event.checkOut().toString()
            ));

            statisticsRepository.save(doc);
        } catch (Exception e) {
            log.error("Ошибка обработки бронирования", e);
        }
    }
}
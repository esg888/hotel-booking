package com.hotel_v2.events;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hotel_v2.entity.StatisticsDocument;
import com.hotel_v2.repo.StatisticsRepository;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.StringWriter;
import java.util.List;

@Service
public class StatisticsService {
    private final StatisticsRepository statisticsRepository; // Fixed type
    private final ObjectMapper objectMapper;

    public StatisticsService(StatisticsRepository statisticsRepository, ObjectMapper objectMapper) {
        this.statisticsRepository = statisticsRepository;
        this.objectMapper = objectMapper;
    }

    public byte[] exportToCsv() throws IOException {
        List<StatisticsDocument> data = statisticsRepository.findAll();
        StringWriter writer = new StringWriter();
        CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT
                .withHeader("Event Type", "Timestamp", "User ID", "Check In", "Check Out"));

        for (StatisticsDocument doc : data) {
            String userId = doc.getData().get("userId").toString();
            String checkIn = doc.getData().containsKey("checkIn") ? doc.getData().get("checkIn").toString() : "";
            String checkOut = doc.getData().containsKey("checkOut") ? doc.getData().get("checkOut").toString() : "";

            csvPrinter.printRecord(doc.getEventType(), doc.getTimestamp(), userId, checkIn, checkOut);
        }

        csvPrinter.flush();
        return writer.toString().getBytes();
    }
}
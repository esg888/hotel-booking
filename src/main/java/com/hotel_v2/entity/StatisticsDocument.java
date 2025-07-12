package com.hotel_v2.entity;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Map;

@Document(collection = "statistics")
@Data
public class StatisticsDocument {
    private String id;
    private String eventType;
    private LocalDateTime timestamp;
    private Map<String, Object> data;
}
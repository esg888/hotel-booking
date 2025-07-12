package com.hotel_v2.repo;
import com.hotel_v2.entity.StatisticsDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface StatisticsRepository extends MongoRepository<StatisticsDocument, String> {
    List<StatisticsDocument> findAll();
}
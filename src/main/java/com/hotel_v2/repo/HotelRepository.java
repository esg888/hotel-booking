package com.hotel_v2.repo;

import com.hotel_v2.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface HotelRepository
        extends JpaRepository<Hotel, Long>, JpaSpecificationExecutor<Hotel> {}
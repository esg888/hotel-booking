package com.hotel_v2.specification;

import com.hotel_v2.entity.Room;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class RoomSpecifications {
    public static Specification<Room> build(RoomSearchSpec spec) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (spec.getId() != null) {
                predicates.add(cb.equal(root.get("id"), spec.getId()));
            }
            if (spec.getName() != null && !spec.getName().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("name")), "%" + spec.getName().toLowerCase() + "%"));
            }
            if (spec.getMinPrice() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), spec.getMinPrice()));
            }
            if (spec.getMaxPrice() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), spec.getMaxPrice()));
            }
            if (spec.getMaxGuests() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("maxGuests"), spec.getMaxGuests()));
            }
            if (spec.getHotelId() != null) {
                predicates.add(cb.equal(root.get("hotel").get("id"), spec.getHotelId()));
            }

            // Фильтрация по датам заезда и выезда
            if (spec.getCheckIn() != null && spec.getCheckOut() != null) {
                predicates.add(cb.not(cb.or(
                        cb.between(root.get("unavailableDates"), spec.getCheckIn(), spec.getCheckOut()),
                        cb.between(root.get("unavailableDates"), spec.getCheckIn(), spec.getCheckOut())
                )));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
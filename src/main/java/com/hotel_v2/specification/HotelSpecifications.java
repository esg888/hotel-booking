package com.hotel_v2.specification;

import com.hotel_v2.entity.Hotel;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class HotelSpecifications {
    public static Specification<Hotel> build(HotelSearchSpec spec) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (spec.getId() != null) {
                predicates.add(cb.equal(root.get("id"), spec.getId()));
            }
            if (spec.getName() != null && !spec.getName().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("name")), "%" + spec.getName().toLowerCase() + "%"));
            }
            if (spec.getTitle() != null && !spec.getTitle().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("title")), "%" + spec.getTitle().toLowerCase() + "%"));
            }
            if (spec.getCity() != null && !spec.getCity().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("city")), "%" + spec.getCity().toLowerCase() + "%"));
            }
            if (spec.getAddress() != null && !spec.getAddress().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("address")), "%" + spec.getAddress().toLowerCase() + "%"));
            }
            if (spec.getMinDistance() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("distanceFromCenter"), spec.getMinDistance()));
            }
            if (spec.getMaxDistance() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("distanceFromCenter"), spec.getMaxDistance()));
            }
            if (spec.getMinRating() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("rating"), spec.getMinRating()));
            }
            if (spec.getMaxRating() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("rating"), spec.getMaxRating()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

}

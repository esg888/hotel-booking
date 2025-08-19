package com.hotel_v2.dtoWeb;

import com.hotel_v2.entity.Booking;
import com.hotel_v2.entity.RoleType;
import com.hotel_v2.entity.UserEntity;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    private Long id;
    private String name;
    private String password;
    private String email;
     private List<RoleType> roles = new ArrayList<>();
    private List<Booking>  bookings = new ArrayList<>();
}

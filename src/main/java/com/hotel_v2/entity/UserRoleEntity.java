package com.hotel_v2.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
@Entity
@Table(name = "user_roles")
public class UserRoleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING) // Сохраняем enum как строку в БД
    private RoleType role;       // е String!

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
}

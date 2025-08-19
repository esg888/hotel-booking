package com.hotel_v2.entity;

public enum RoleType {
    ROLE_USER,
    ROLE_ADMIN;

    public String getSimpleName() {
        return this.name().replace("ROLE_", "");
    }
 }

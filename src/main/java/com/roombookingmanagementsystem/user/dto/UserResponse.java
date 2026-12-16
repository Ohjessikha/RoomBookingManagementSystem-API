package com.roombookingmanagementsystem.user.dto;

import java.time.Instant;

import com.roombookingmanagementsystem.user.model.Role;
import com.roombookingmanagementsystem.user.model.User;

public record UserResponse(
        String id,
        String name,
        String email,
        Role role,
        Instant createdAt
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt()
        );
    }
}

package com.roombookingmanagementsystem.auth.dto;

import com.roombookingmanagementsystem.user.dto.UserResponse;

public record AuthResponse(
        String token,
        String tokenType,
        long expiresIn,
        UserResponse user
) {
}

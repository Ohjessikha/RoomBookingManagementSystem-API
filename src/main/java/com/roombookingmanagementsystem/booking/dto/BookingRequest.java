package com.roombookingmanagementsystem.booking.dto;

import java.time.Instant;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record BookingRequest(

        @NotBlank(message = "Room ID is required")
        String roomId,

        @NotNull(message = "Start time is required")
        Instant startTime,

        @NotNull(message = "End time is required")
        Instant endTime,

        @NotBlank(message = "Purpose is required")
        @Size(max = 300, message = "Purpose must not exceed 300 characters")
        String purpose
) {}
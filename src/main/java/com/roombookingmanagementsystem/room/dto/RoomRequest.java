
package com.roombookingmanagementsystem.room.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RoomRequest(

        @NotBlank(message = "Room number is required")
        @Size(max = 20, message = "Room number must not exceed 20 characters")
        String roomNumber,

        @NotBlank(message = "Room name is required")
        @Size(max = 100, message = "Room name must not exceed 100 characters")
        String name,

        @NotBlank(message = "Room location is required")
        @Size(max = 150, message = "Location must not exceed 150 characters")
        String location,

        @NotNull(message = "Room capacity is required")
        @Min(value = 1, message = "Room capacity must be at least 1")
        Integer capacity,

        @Size(max = 500, message = "Description must not exceed 500 characters")
        String description
) {
}

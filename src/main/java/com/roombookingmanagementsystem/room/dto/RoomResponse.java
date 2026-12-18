
package com.roombookingmanagementsystem.room.dto;

import java.time.Instant;

import com.roombookingmanagementsystem.room.model.Room;

public record RoomResponse(
        String id,
        String roomNumber,
        String name,
        String location,
        int capacity,
        String description,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {

    public static RoomResponse from(Room room) {
        return new RoomResponse(
                room.getId(),
                room.getRoomNumber(),
                room.getName(),
                room.getLocation(),
                room.getCapacity(),
                room.getDescription(),
                room.isActive(),
                room.getCreatedAt(),
                room.getUpdatedAt()
        );
    }
}


package com.roombookingmanagementsystem.booking.dto;

import java.time.Instant;

import com.roombookingmanagementsystem.booking.model.Booking;
import com.roombookingmanagementsystem.booking.model.BookingStatus;

public record BookingResponse(
        String id,
        String roomId,
        String userId,
        Instant startTime,
        Instant endTime,
        String purpose,
        BookingStatus status,
        Instant createdAt,
        Instant updatedAt
) {

    public static BookingResponse from(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getRoomId(),
                booking.getUserId(),
                booking.getStartTime(),
                booking.getEndTime(),
                booking.getPurpose(),
                booking.getStatus(),
                booking.getCreatedAt(),
                booking.getUpdatedAt()
        );
    }
}

package com.roombookingmanagementsystem.booking.repository;

import java.time.Instant;
import java.util.List;
import java.util.Collection;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.roombookingmanagementsystem.booking.model.Booking;
import com.roombookingmanagementsystem.booking.model.BookingStatus;

public interface BookingRepository
        extends MongoRepository<Booking, String> {

    List<Booking> findByUserIdOrderByCreatedAtDesc(
            String userId);

    List<Booking> findAllByOrderByCreatedAtDesc();

    boolean existsByRoomIdAndStatusInAndStartTimeLessThanAndEndTimeGreaterThan(
            String roomId,
            Collection<BookingStatus> statuses,
            Instant requestedEnd,
            Instant requestedStart
    );
}
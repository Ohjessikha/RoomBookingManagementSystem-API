
package com.roombookingmanagementsystem.booking.service;

import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.roombookingmanagementsystem.booking.dto.BookingRequest;
import com.roombookingmanagementsystem.booking.dto.BookingResponse;
import com.roombookingmanagementsystem.booking.model.Booking;
import com.roombookingmanagementsystem.booking.model.BookingStatus;
import com.roombookingmanagementsystem.booking.repository.BookingRepository;
import com.roombookingmanagementsystem.room.model.Room;
import com.roombookingmanagementsystem.room.repository.RoomRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    public BookingService(
            BookingRepository bookingRepository,
            RoomRepository roomRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
    }

    public BookingResponse createBooking(
            BookingRequest request,
            String userId) {

        if (!request.endTime().isAfter(request.startTime())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End time must be after start time"
            );
        }

        Room room = roomRepository.findById(request.roomId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Room not found"
                ));

        if (!room.isActive()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "This room is not available"
            );
        }

        List<BookingStatus> blockingStatuses =
                List.of(BookingStatus.PENDING, BookingStatus.CONFIRMED);

        boolean conflict =
                bookingRepository
                        .existsByRoomIdAndStatusInAndStartTimeLessThanAndEndTimeGreaterThan(
                                request.roomId(),
                                blockingStatuses,
                                request.endTime(),
                                request.startTime()
                        );

        if (conflict) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This room is already booked for the selected time"
            );
        }

        Booking booking = new Booking(
                request.roomId(),
                userId,
                request.startTime(),
                request.endTime(),
                request.purpose().trim()
        );

        return BookingResponse.from(
                bookingRepository.save(booking)
        );
    }

    public List<BookingResponse> getUserBookings(String userId) {
        return bookingRepository
                .findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(BookingResponse::from)
                .toList();
    }

    public List<BookingResponse> getAllBookings() {
        return bookingRepository
                .findAllByOrderByCreatedAtDesc()
                .stream()
                .map(BookingResponse::from)
                .toList();
    }

    public BookingResponse getUserBooking(
            String bookingId,
            String userId) {

        Booking booking = findBooking(bookingId);

        if (!booking.getUserId().equals(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot view another user's booking"
            );
        }

        return BookingResponse.from(booking);
    }

    public BookingResponse cancelUserBooking(
            String bookingId,
            String userId) {

        Booking booking = findBooking(bookingId);

        if (!booking.getUserId().equals(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot cancel another user's booking"
            );
        }

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Booking is already cancelled"
            );
        }

        booking.setStatus(BookingStatus.CANCELLED);
        booking.setUpdatedAt(Instant.now());

        return BookingResponse.from(
                bookingRepository.save(booking)
        );
    }

    private Booking findBooking(String bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Booking not found"
                ));
    }
}

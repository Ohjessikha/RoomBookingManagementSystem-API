
package com.roombookingmanagementsystem.booking.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.roombookingmanagementsystem.booking.dto.BookingRequest;
import com.roombookingmanagementsystem.booking.dto.BookingResponse;
import com.roombookingmanagementsystem.booking.service.BookingService;
import com.roombookingmanagementsystem.user.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final UserService userService;

    public BookingController(
            BookingService bookingService,
            UserService userService) {
        this.bookingService = bookingService;
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse createBooking(
            @Valid @RequestBody BookingRequest request,
            Authentication authentication) {

        String userId = userService
                .getByEmail(authentication.getName())
                .id();

        return bookingService.createBooking(request, userId);
    }

    @GetMapping
    public List<BookingResponse> getMyBookings(
            Authentication authentication) {

        String userId = userService
                .getByEmail(authentication.getName())
                .id();

        return bookingService.getUserBookings(userId);
    }

    @GetMapping("/{id}")
    public BookingResponse getMyBooking(
            @PathVariable String id,
            Authentication authentication) {

        String userId = userService
                .getByEmail(authentication.getName())
                .id();

        return bookingService.getUserBooking(id, userId);
    }

    @PatchMapping("/{id}/cancel")
    public BookingResponse cancelBooking(
            @PathVariable String id,
            Authentication authentication) {

        String userId = userService
                .getByEmail(authentication.getName())
                .id();

        return bookingService.cancelUserBooking(id, userId);
    }
}

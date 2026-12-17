
package com.bookingsystem.Cinebook.controller;

import com.bookingsystem.Cinebook.model.Booking;
import com.bookingsystem.Cinebook.service.BookingService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService)
    {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<Booking> addBooking(
            @RequestParam Long userId,
            @RequestParam Long showId,
            @RequestParam Long showSeatId) {

        Booking booking = bookingService.addBooking(
                userId, showId, showSeatId);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(booking);
    }
}

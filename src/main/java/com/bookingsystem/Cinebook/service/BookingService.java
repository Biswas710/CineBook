
package com.bookingsystem.Cinebook.service;

import com.bookingsystem.Cinebook.model.*;
import com.bookingsystem.Cinebook.repository.*;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;

    public BookingService(
            BookingRepository bookingRepository,
            UserRepository userRepository,
            ShowRepository showRepository,
            ShowSeatRepository showSeatRepository) {

        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
    }

    @Transactional
    public Booking addBooking(
            Long userId,
            Long showId,
            Long showSeatId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Show not found"));

        ShowSeat showSeat = showSeatRepository.findById(showSeatId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "ShowSeat not found"));

        if (!showSeat.getShow().getId().equals(showId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Seat does not belong to this show");
        }

        if (showSeat.getStatus() == SeatStatus.BOOKED) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Seat is already booked");
        }

        showSeat.setStatus(SeatStatus.BOOKED);
        showSeatRepository.save(showSeat);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShow(show);
        booking.setShowSeat(showSeat);
        booking.setBookingDate(LocalDateTime.now());
        booking.setStatus("CONFIRMED");

        return bookingRepository.save(booking);
    }
}

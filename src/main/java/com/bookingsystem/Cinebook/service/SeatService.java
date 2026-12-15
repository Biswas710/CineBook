
package com.bookingsystem.Cinebook.service;

import com.bookingsystem.Cinebook.model.Seat;
import com.bookingsystem.Cinebook.model.Screen;
import com.bookingsystem.Cinebook.repository.SeatRepository;
import com.bookingsystem.Cinebook.repository.ScreenRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SeatService {

    private final SeatRepository seatRepository;
    private final ScreenRepository screenRepository;

    public SeatService(
            SeatRepository seatRepository,
            ScreenRepository screenRepository) {

        this.seatRepository = seatRepository;
        this.screenRepository = screenRepository;
    }

    // Add seat to a screen
    public Seat addSeat(Long screenId, Seat seat) {

        Screen screen = screenRepository.findById(screenId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Screen not found"));

        if (seatRepository.existsByScreenIdAndSeatNumber(
                screenId, seat.getSeatNumber())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Seat already exists");
        }

        seat.setScreen(screen);

        return seatRepository.save(seat);
    }

    // Get all seats
    public List<Seat> getAllSeats() {
        return seatRepository.findAll();
    }

    // Get seat by ID
    public Seat getSeatById(Long id) {

        return seatRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Seat not found"));
    }

    // Get all seats of a screen
    public List<Seat> getSeatsByScreen(Long screenId) {

        if (!screenRepository.existsById(screenId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Screen not found");
        }

        return seatRepository.findByScreenId(screenId);
    }

    // Update seat
    public Seat updateSeat(Long id, Seat updatedSeat) {

        Seat existing = getSeatById(id);

        if (!existing.getSeatNumber().equals(
                updatedSeat.getSeatNumber())
                && seatRepository.existsByScreenIdAndSeatNumber(
                existing.getScreen().getId(),
                updatedSeat.getSeatNumber())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Seat number already exists");
        }

        existing.setSeatNumber(updatedSeat.getSeatNumber());
        existing.setSeatType(updatedSeat.getSeatType());

        return seatRepository.save(existing);
    }

    // Delete seat
    public void deleteSeat(Long id) {

        Seat seat = getSeatById(id);

        seatRepository.delete(seat);
    }
}

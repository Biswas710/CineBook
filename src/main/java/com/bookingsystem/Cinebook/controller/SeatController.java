
package com.bookingsystem.Cinebook.controller;

import com.bookingsystem.Cinebook.model.Seat;
import com.bookingsystem.Cinebook.service.SeatService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    // Add seat to screen
    @PostMapping("/screen/{screenId}")
    public ResponseEntity<Seat> addSeat(
            @PathVariable Long screenId,
            @RequestBody Seat seat) {

        return new ResponseEntity<>(
                seatService.addSeat(screenId, seat),
                HttpStatus.CREATED
        );
    }

    // Get all seats
    @GetMapping
    public ResponseEntity<List<Seat>> getAllSeats() {

        return ResponseEntity.ok(seatService.getAllSeats());
    }

    // Get seat by ID
    @GetMapping("/{id}")
    public ResponseEntity<Seat> getSeatById(
            @PathVariable Long id) {

        return ResponseEntity.ok(seatService.getSeatById(id));
    }

    // Get seats belonging to a screen
    @GetMapping("/screen/{screenId}")
    public ResponseEntity<List<Seat>> getSeatsByScreen(
            @PathVariable Long screenId) {

        return ResponseEntity.ok(
                seatService.getSeatsByScreen(screenId)
        );
    }

    // Update seat
    @PutMapping("/{id}")
    public ResponseEntity<Seat> updateSeat(
            @PathVariable Long id,
            @RequestBody Seat seat) {

        return ResponseEntity.ok(
                seatService.updateSeat(id, seat)
        );
    }

    // Delete seat
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSeat(
            @PathVariable Long id) {

        seatService.deleteSeat(id);

        return ResponseEntity.ok("Seat deleted successfully");
    }
}

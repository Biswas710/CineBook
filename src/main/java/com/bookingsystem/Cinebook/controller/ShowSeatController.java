
package com.bookingsystem.Cinebook.controller;

import com.bookingsystem.Cinebook.model.ShowSeat;
import com.bookingsystem.Cinebook.service.ShowSeatService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/show-seats")
public class ShowSeatController {

    private final ShowSeatService showSeatService;

    public ShowSeatController(ShowSeatService showSeatService) {
        this.showSeatService = showSeatService;
    }

    // Get all show seats
    @GetMapping
    public List<ShowSeat> getAllShowSeats() {
        return showSeatService.getAllShowSeats();
    }

    // Get show seat by ID
    @GetMapping("/{id}")
    public ShowSeat getShowSeatById(@PathVariable Long id) {
        return showSeatService.getShowSeatById(id);
    }

    // Get all seats for a show
    @GetMapping("/show/{showId}")
    public List<ShowSeat> getSeatsByShow(@PathVariable Long showId) {
        return showSeatService.getSeatsByShow(showId);
    }

    // Get available seats for a show
    @GetMapping("/show/{showId}/available")
    public List<ShowSeat> getAvailableSeats(@PathVariable Long showId) {
        return showSeatService.getAvailableSeats(showId);
    }
}

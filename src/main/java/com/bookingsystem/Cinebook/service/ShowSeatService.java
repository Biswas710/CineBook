
package com.bookingsystem.Cinebook.service;

import com.bookingsystem.Cinebook.model.ShowSeat;
import com.bookingsystem.Cinebook.model.SeatStatus;
import com.bookingsystem.Cinebook.repository.ShowSeatRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ShowSeatService {

    private final ShowSeatRepository showSeatRepository;

    public ShowSeatService(ShowSeatRepository showSeatRepository) {
        this.showSeatRepository = showSeatRepository;
    }

    // Get all show seats
    public List<ShowSeat> getAllShowSeats() {
        return showSeatRepository.findAll();
    }

    // Get show seat by ID
    public ShowSeat getShowSeatById(Long id) {

        return showSeatRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Show seat not found"
                        ));
    }

    // Get all seats for a particular show
    public List<ShowSeat> getSeatsByShow(Long showId) {

        return showSeatRepository.findByShowId(showId);
    }

    // Get available seats for a particular show
    public List<ShowSeat> getAvailableSeats(Long showId) {

        return showSeatRepository.findByShowIdAndStatus(
                showId,
                SeatStatus.AVAILABLE
        );
    }
}

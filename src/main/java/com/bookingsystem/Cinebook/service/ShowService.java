
package com.bookingsystem.Cinebook.service;

import com.bookingsystem.Cinebook.model.*;
import com.bookingsystem.Cinebook.repository.*;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final ScreenRepository screenRepository;
    private final SeatRepository seatRepository;
    private final ShowSeatRepository showSeatRepository;

    public ShowService(
            ShowRepository showRepository,
            MovieRepository movieRepository,
            ScreenRepository screenRepository,
            SeatRepository seatRepository,
            ShowSeatRepository showSeatRepository) {

        this.showRepository = showRepository;
        this.movieRepository = movieRepository;
        this.screenRepository = screenRepository;
        this.seatRepository = seatRepository;
        this.showSeatRepository = showSeatRepository;
    }

    @Transactional
    public void addShow(Show show) {

        // 1. Fetch existing Movie
        Movie movie = movieRepository.findById(
                show.getMovie().getId()
        ).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Movie not found"));

        // 2. Fetch existing Screen
        Screen screen = screenRepository.findById(
                show.getScreen().getId()
        ).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Screen not found"));

        show.setMovie(movie);
        show.setScreen(screen);

        // 3. Save Show
        Show savedShow = showRepository.save(show);

        // 4. Get all physical seats of this screen
        List<Seat> seats = seatRepository.findByScreenId(
                screen.getId()
        );

        if (seats.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "This screen has no seats"
            );
        }

        // 5. Generate ShowSeat for every physical seat
        List<ShowSeat> showSeats = new ArrayList<>();

        for (Seat seat : seats) {

            ShowSeat showSeat = new ShowSeat();

            showSeat.setShow(savedShow);
            showSeat.setSeat(seat);
            showSeat.setStatus(SeatStatus.AVAILABLE);

            showSeats.add(showSeat);
        }

        // 6. Save all ShowSeats
        showSeatRepository.saveAll(showSeats);
    }

    public List<Show> getAllShows() {
        return showRepository.findAll();
    }

    public java.util.Optional<Show> getShowById(Long id) {
        return showRepository.findById(id);
    }
}

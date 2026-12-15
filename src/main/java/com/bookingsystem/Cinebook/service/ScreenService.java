
package com.bookingsystem.Cinebook.service;

import com.bookingsystem.Cinebook.model.Screen;
import com.bookingsystem.Cinebook.model.Theatre;
import com.bookingsystem.Cinebook.repository.ScreenRepository;
import com.bookingsystem.Cinebook.repository.TheatreRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class ScreenService {

    private final ScreenRepository screenRepository;
    private final TheatreRepository theatreRepository;

    public ScreenService(
            ScreenRepository screenRepository,
            TheatreRepository theatreRepository) {

        this.screenRepository = screenRepository;
        this.theatreRepository = theatreRepository;
    }

    // Add screen
    public Screen addScreen(Long theatreId, Screen screen) {

        Theatre theatre = theatreRepository.findById(theatreId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Theatre not found"));

        if (screenRepository.existsByTheatreIdAndScreenNumber(
                theatreId, screen.getScreenNumber())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Screen already exists");
        }

        screen.setTheatre(theatre);

        return screenRepository.save(screen);
    }

    // Get all screens
    public List<Screen> getAllScreens() {
        return screenRepository.findAll();
    }

    // Get screen by ID
    public Screen getScreenById(Long id) {

        return screenRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Screen not found"));
    }

    // Get screens of a particular theatre
    public List<Screen> getScreensByTheatre(Long theatreId) {

        if (!theatreRepository.existsById(theatreId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Theatre not found");
        }

        return screenRepository.findByTheatreId(theatreId);
    }

    // Update screen
    public Screen updateScreen(Long id, Screen updatedScreen) {

        Screen existing = getScreenById(id);

        existing.setScreenNumber(updatedScreen.getScreenNumber());
        existing.setTotalSeats(updatedScreen.getTotalSeats());
        existing.setScreenType(updatedScreen.getScreenType());
        existing.setActive(updatedScreen.isActive());

        return screenRepository.save(existing);
    }

    // Delete screen
    public void deleteScreen(Long id) {

        Screen screen = getScreenById(id);

        screenRepository.delete(screen);
    }
}

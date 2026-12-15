
package com.bookingsystem.Cinebook.service;

import com.bookingsystem.Cinebook.model.Theatre;
import com.bookingsystem.Cinebook.repository.TheatreRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class TheatreService {

    private final TheatreRepository theatreRepository;

    public TheatreService(TheatreRepository theatreRepository) {
        this.theatreRepository = theatreRepository;
    }

    public Theatre addTheatre(Theatre theatre) {
        return theatreRepository.save(theatre);
    }

    public List<Theatre> getAllTheatres() {
        return theatreRepository.findAll();
    }

    public Theatre getTheatreById(Long id) {
        return theatreRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Theatre not found"
                        ));
    }

    public Theatre updateTheatre(Long id, Theatre updatedTheatre) {

        Theatre existing = getTheatreById(id);

        existing.setName(updatedTheatre.getName());
        existing.setCity(updatedTheatre.getCity());
        existing.setAddress(updatedTheatre.getAddress());
        existing.setPincode(updatedTheatre.getPincode());
        existing.setContactNumber(updatedTheatre.getContactNumber());
        existing.setActive(updatedTheatre.isActive());

        return theatreRepository.save(existing);
    }

    public void deleteTheatre(Long id) {
        Theatre theatre = getTheatreById(id);
        theatreRepository.delete(theatre);
    }
}

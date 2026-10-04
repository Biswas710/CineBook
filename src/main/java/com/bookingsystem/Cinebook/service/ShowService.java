package com.bookingsystem.Cinebook.service;

import com.bookingsystem.Cinebook.model.Show;
import com.bookingsystem.Cinebook.repository.ShowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShowService {
    @Autowired
     ShowRepository showRepository;
    public void addShow(Show show) {
        showRepository.save(show);
    }

    public List<Show> getAllShows() {
        return showRepository.findAll();
    }

    public Optional<Show> getShowById(Long id) {
        return showRepository.findById(id);
    }
}

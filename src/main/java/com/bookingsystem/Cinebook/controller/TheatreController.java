
package com.bookingsystem.Cinebook.controller;

import com.bookingsystem.Cinebook.model.Theatre;
import com.bookingsystem.Cinebook.service.TheatreService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theatres")
public class TheatreController {

    private final TheatreService theatreService;

    public TheatreController(TheatreService theatreService) {
        this.theatreService = theatreService;
    }

    // Add a theatre
    @PostMapping
    public ResponseEntity<Theatre> addTheatre(
            @RequestBody Theatre theatre) {

        Theatre saved = theatreService.addTheatre(theatre);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Get all theatres
    @GetMapping
    public ResponseEntity<List<Theatre>> getAllTheatres() {

        return ResponseEntity.ok(
                theatreService.getAllTheatres()
        );
    }

    // Get theatre by ID
    @GetMapping("/{id}")
    public ResponseEntity<Theatre> getTheatreById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                theatreService.getTheatreById(id)
        );
    }

    // Update theatre
    @PutMapping("/{id}")
    public ResponseEntity<Theatre> updateTheatre(
            @PathVariable Long id,
            @RequestBody Theatre theatre) {

        return ResponseEntity.ok(
                theatreService.updateTheatre(id, theatre)
        );
    }

    // Delete theatre
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTheatre(
            @PathVariable Long id) {

        theatreService.deleteTheatre(id);

        return ResponseEntity.ok("Theatre deleted successfully");
    }
}

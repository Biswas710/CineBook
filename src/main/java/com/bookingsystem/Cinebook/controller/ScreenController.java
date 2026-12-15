
package com.bookingsystem.Cinebook.controller;

import com.bookingsystem.Cinebook.model.Screen;
import com.bookingsystem.Cinebook.service.ScreenService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/screens")
public class ScreenController {

    private final ScreenService screenService;

    public ScreenController(ScreenService screenService) {
        this.screenService = screenService;
    }

    // Add screen to a theatre
    @PostMapping("/theatre/{theatreId}")
    public ResponseEntity<Screen> addScreen(
            @PathVariable Long theatreId,
            @RequestBody Screen screen) {

        return new ResponseEntity<>(
                screenService.addScreen(theatreId, screen),
                HttpStatus.CREATED
        );
    }

    // Get all screens
    @GetMapping
    public ResponseEntity<List<Screen>> getAllScreens() {

        return ResponseEntity.ok(screenService.getAllScreens());
    }

    // Get screen by ID
    @GetMapping("/{id}")
    public ResponseEntity<Screen> getScreenById(
            @PathVariable Long id) {

        return ResponseEntity.ok(screenService.getScreenById(id));
    }

    // Get screens belonging to a theatre
    @GetMapping("/theatre/{theatreId}")
    public ResponseEntity<List<Screen>> getScreensByTheatre(
            @PathVariable Long theatreId) {

        return ResponseEntity.ok(
                screenService.getScreensByTheatre(theatreId)
        );
    }

    // Update screen
    @PutMapping("/{id}")
    public ResponseEntity<Screen> updateScreen(
            @PathVariable Long id,
            @RequestBody Screen screen) {

        return ResponseEntity.ok(
                screenService.updateScreen(id, screen)
        );
    }

    // Delete screen
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteScreen(
            @PathVariable Long id) {

        screenService.deleteScreen(id);

        return ResponseEntity.ok("Screen deleted successfully");
    }
}

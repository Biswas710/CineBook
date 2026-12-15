
package com.bookingsystem.Cinebook.controller;

import com.bookingsystem.Cinebook.model.Show;
import com.bookingsystem.Cinebook.service.ShowService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/show")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @PostMapping("/addShow")
    public ResponseEntity<String> addShow(@RequestBody Show show) {

        showService.addShow(show);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Show and ShowSeats created successfully");
    }

    @GetMapping("/getAllShows")
    public ResponseEntity<List<Show>> getAllShows() {
        return ResponseEntity.ok(showService.getAllShows());
    }

    @GetMapping("/getShowById/{id}")
    public ResponseEntity<Show> getShowById(@PathVariable Long id) {

        Optional<Show> show = showService.getShowById(id);

        return show.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

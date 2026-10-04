package com.bookingsystem.Cinebook.controller;

import com.bookingsystem.Cinebook.model.Show;
import com.bookingsystem.Cinebook.service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/show")
public class ShowController {
    @Autowired
    ShowService showService;
    @PostMapping("/addShow")
    String addShow(@RequestBody Show show){
        showService.addShow(show);
        return "Added";

    }
    @GetMapping("/getAllShows")
    List<Show>getAllShows(){
        return showService.getAllShows();
    }
    @GetMapping("/getShowById/{id}")
    Optional<Show> getShowId(@PathVariable Long id){
        return showService.getShowById(id);
    }
}

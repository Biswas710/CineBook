package com.bookingsystem.Cinebook.service;

import com.bookingsystem.Cinebook.exception.NotFoundException;
import com.bookingsystem.Cinebook.model.Movie;
import com.bookingsystem.Cinebook.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    @Autowired
    MovieRepository movieRepository;
    public void add(Movie movie) {
         movieRepository.save(movie);
    }
    public Movie getMovies(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Movie with id " + id + " not found"
                        )
                );
    }
    public List<Movie> getMoviesByGenre(String genre) {
        return movieRepository.getMoviesByGenre(genre);
    }
    @Cacheable(value="movies")
    public List<Movie> getAllMovies() {
        System.out.println("Called");
        return movieRepository.findAll();
    }

    public String update(Long id,Movie movie) {
        Movie movie1=movieRepository.findById(id).orElseThrow();
        movie1.setTitle(movie.getTitle());
        movie1.setGenre(movie.getGenre());
        movie1.setLanguage(movie.getLanguage());
        movie1.setDuration(movie.getDuration());
        movieRepository.save(movie1);
        return "Yes";

    }
   @CacheEvict(value="movies",key="#id")
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);

    }
}

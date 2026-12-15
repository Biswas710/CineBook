package com.bookingsystem.Cinebook.controller;

import com.bookingsystem.Cinebook.exception.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControAdv {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<String> handleMovieNotFound(
            NotFoundException ex) {

        return new ResponseEntity<>(
                ex.getMessage(),
                HttpStatus.NOT_FOUND
        );
    }
}

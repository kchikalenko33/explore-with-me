package com.example.explore_with_me.controller;

import com.example.explore_with_me.exception.EntityNotFoundException;
import com.example.explore_with_me.exception.ErrorInfo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDate;

@RestControllerAdvice
public class MainHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorInfo> handleEntityNotFoundException(EntityNotFoundException ex) {
        ErrorInfo error = new ErrorInfo(ex.getMessage(), ex.getClass().getName(), LocalDate.now());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}

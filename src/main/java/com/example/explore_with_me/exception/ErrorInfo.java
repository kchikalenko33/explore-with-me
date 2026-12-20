package com.example.explore_with_me.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class ErrorInfo {
    private String description;
    private String error;
    private LocalDate date;
}

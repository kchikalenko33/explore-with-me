package com.example.explore_with_me.controller;

import com.example.explore_with_me.dto.EventInDto;
import com.example.explore_with_me.dto.EventOutDto;
import com.example.explore_with_me.model.Event;
import com.example.explore_with_me.service.EventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@Slf4j
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;

    @PostMapping(path = "/users/{userId}/events")
    public ResponseEntity<EventOutDto> create(@PathVariable("userId") Integer userId, @RequestBody EventInDto event) {
        log.info("");
        return ResponseEntity.status(HttpStatus.CREATED).body(eventService.create(userId, event));
    }
}

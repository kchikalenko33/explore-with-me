package com.example.explore_with_me.controller;

import com.example.explore_with_me.dto.EventInDto;
import com.example.explore_with_me.dto.EventOutDto;
import com.example.explore_with_me.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users/{userId}/events")
@Slf4j
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;

    @PostMapping()
    public ResponseEntity<EventOutDto> create(@PathVariable("userId") Integer userId,
                                              @Valid @RequestBody EventInDto event) {
        log.debug("EventController: Запрос на создание события: userId={}", userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(eventService.create(userId, event));
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<EventOutDto> readById(@PathVariable("userId") Integer userId,
                                                @PathVariable("eventId") Integer eventId) {
        log.debug("EventController: Запрос на получение события: userId={}, eventId={}", userId, eventId);
        return ResponseEntity.ok(eventService.readById(userId, eventId));
    }

    @GetMapping()
    public ResponseEntity<List<EventOutDto>> read(@PathVariable("userId") Integer userId,
                                                  @RequestParam(defaultValue = "0") Integer from,
                                                  @RequestParam(defaultValue = "10") Integer size) {
        log.debug("EventController: Запрос на получение событий: userId={}", userId);
        return ResponseEntity.ok(eventService.read(userId, from, size));
    }
}

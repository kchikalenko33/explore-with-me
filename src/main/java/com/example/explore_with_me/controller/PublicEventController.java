package com.example.explore_with_me.controller;

import com.example.explore_with_me.dto.EventOutDto;
import com.example.explore_with_me.service.EventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/events")
public class PublicEventController {
    private final EventService eventService;

    @GetMapping("/{eventId}")
    public ResponseEntity<EventOutDto> readById(@PathVariable Integer eventId) {
        log.debug("PublicEventController: Запрос на получение события: eventId={}", eventId);
        return ResponseEntity.ok(eventService.readPublicById(eventId));
    }
}

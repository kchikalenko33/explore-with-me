package com.example.explore_with_me.controller;

import com.example.explore_with_me.dto.EventOutDto;
import com.example.explore_with_me.service.RequestService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/users/{userId}/requests")
public class RequestController {
    private final RequestService requestService;

    @PostMapping
    public ResponseEntity<EventOutDto> create(@PathVariable Integer userId, @RequestParam Integer eventId) {
        log.debug("RequestController: запрос подачи заявки на событие eventId={} от userId={}", eventId, userId);
        return ResponseEntity.ok(requestService.create(userId, eventId));
    }
}

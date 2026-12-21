package com.example.explore_with_me.controller;

import com.example.explore_with_me.dto.EventAdminUpdateInDto;
import com.example.explore_with_me.dto.EventOutDto;
import com.example.explore_with_me.service.AdminEventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/events")
@Slf4j
@RequiredArgsConstructor
public class AdminEventsController {
    private final AdminEventService adminEventService;

    @PatchMapping("{eventId}")
    public ResponseEntity<EventOutDto> update(@PathVariable Integer eventId,
                                              @Valid @RequestBody EventAdminUpdateInDto eventAdminUpdateInDto) {
        log.debug("AdminEventService: Запрос на изменение уже события администратором");
        return ResponseEntity.ok(adminEventService.update(eventId, eventAdminUpdateInDto));
    }
}

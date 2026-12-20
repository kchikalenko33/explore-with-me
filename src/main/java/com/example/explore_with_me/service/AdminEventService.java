package com.example.explore_with_me.service;

import com.example.explore_with_me.dto.EventAdminUpdateInDto;
import com.example.explore_with_me.dto.EventOutDto;
import com.example.explore_with_me.exception.EntityNotFoundException;
import com.example.explore_with_me.model.Event;
import com.example.explore_with_me.model.EventStatus;
import com.example.explore_with_me.model.State;
import com.example.explore_with_me.repositories.CategoryRepository;
import com.example.explore_with_me.repositories.EventRepository;
import com.example.explore_with_me.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;
import java.time.LocalDateTime;

import static com.example.explore_with_me.mapper.EventMapper.toDto;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AdminEventService {
    private static final long MIN_MINUTES_BEFORE_PUBLICATION = 60;

    private final EventRepository eventRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public EventOutDto update(Integer eventId, EventAdminUpdateInDto eventAdminUpdateInDto) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new EntityNotFoundException("Событие с таким id не найдено"));

        applyUpdates(event, eventAdminUpdateInDto);
        applyStateAction(event, eventAdminUpdateInDto.getStateAction());

        return toDto(event);
    }

    private void applyUpdates (Event event, EventAdminUpdateInDto dto) {
        if (dto.getName() != null) event.setName(dto.getName());
        if (dto.getAnnotation() != null) event.setAnnotation(dto.getAnnotation());
        if (dto.getDescription() != null) event.setDescription(dto.getDescription());
        if (dto.getPaid() != null) event.setPaid(dto.getPaid());
        if (dto.getPlace() != null) event.setPlace(dto.getPlace());
        if (dto.getMembersLimit() != null) event.setMembersLimit(dto.getMembersLimit());
        if (dto.getEventDate() != null) event.setEventDate(dto.getEventDate());
        if (dto.getRequestModeration() != null) event.setRequestModeration(dto.getRequestModeration());
        if (dto.getCategoryId() != null) {
            event.setCategory(categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new EntityNotFoundException("Категории с таким id не существует")));

        }
    }

    private void applyStateAction(Event event, State action) {
        if (action == null) return;
        switch (action) {
            case PUBLISH_EVENT -> publish(event);
            case REJECT_EVENT  -> reject(event);
        }
    }

    private void publish(Event event) {
        if (event.getStatus() != EventStatus.PENDING) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Событие должно быть в статусе PENDING");
        }
        LocalDateTime now = LocalDateTime.now();
        if (event.getEventDate() == null
                || Duration.between(now, event.getEventDate()).toMinutes() < MIN_MINUTES_BEFORE_PUBLICATION) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "До начала события должно оставаться не менее "
                            + MIN_MINUTES_BEFORE_PUBLICATION + " минут");
        }
        event.setStatus(EventStatus.PUBLISHED);
        event.setPublishedDate(now);
        log.info("AdminEventService: событие id={} опубликовано", event.getId());
    }

    private void reject(Event event) {
        if (event.getStatus() == EventStatus.PUBLISHED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Нельзя отклонить событие в статусе PUBLISHED");
        }
        event.setStatus(EventStatus.CANCELED);
        log.info("AdminEventService: событие id={} переведено в статус CANCELED", event.getId());
    }
}

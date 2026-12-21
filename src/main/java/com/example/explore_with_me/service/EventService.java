package com.example.explore_with_me.service;

import com.example.explore_with_me.dto.EventInDto;
import com.example.explore_with_me.dto.EventOutDto;
import com.example.explore_with_me.exception.EntityNotFoundException;
import com.example.explore_with_me.model.Event;
import com.example.explore_with_me.model.EventStatus;
import com.example.explore_with_me.model.User;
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
import java.util.List;

import static com.example.explore_with_me.mapper.EventMapper.*;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class EventService {
    private final EventRepository eventRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public EventOutDto create(Integer userId, EventInDto eventInDto) {
        User user = findByUserId(userId);
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime eventDate = eventInDto.getEventDate();
        long minutes = Duration.between(now, eventDate).toMinutes();
        if (minutes < 120) {
            log.error("");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "До начала события меньше двух часов");
        }
        Event event = fromDto(eventInDto, userId);
        event.setCreateDate(now);
        event.setInitiator(user);
        event.setCategory(categoryRepository.findById(eventInDto.getCategoryId())
                .orElseThrow(() -> new EntityNotFoundException("Категории с таким id не существует")));
        event.setStatus(EventStatus.PENDING);

        EventOutDto eventOutDto = toDto(eventRepository.save(event));
        log.info("EventService: Событие создано: eventId={}, userId={}", eventOutDto.getId(), userId);
        return eventOutDto;
    }

    public EventOutDto readById(Integer userId, Integer eventId) {
        findByUserId(userId);
        EventOutDto eventOutDto = toDto(eventRepository.findById(eventId)
                .orElseThrow(() -> new EntityNotFoundException("События с таким id не существует")));
        return findEventByInitiatorId(userId, eventOutDto);
    }

    public List<EventOutDto> read(Integer userId, Integer from, Integer size) {
        if (from < 0 || size < 1) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "from должен быть не меньше 0, а size — больше 0"
            );
        }
        findByUserId(userId);
        List<Event> events = eventRepository.findUserEvents(userId, from, size);
        log.info("EventService: Список событий автора: userId={}, from={}, size={}, returned={}",
                userId, from, size, events.size());
        return listToDto(events);
    }

    public EventOutDto readPublicById(Integer eventId) {
        Event event = eventRepository.findByIdAndStatus(eventId, EventStatus.PUBLISHED)
                .orElseThrow(() -> new EntityNotFoundException("События с таким id не существует"));
        log.info("EventService: Событие найдено: eventId={}", eventId);
        return toDto(event);
    }

    private User findByUserId(Integer userId) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Отсутствует userId");
        }
        return userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь с таким id не найден"));
    }

    private EventOutDto findEventByInitiatorId(Integer userId, EventOutDto eventOutDto) {
        if (userId.equals(eventOutDto.getInitiator().getId())) {
            log.info("EventService: Событие найдено: eventId={}, userId={}", eventOutDto.getId(), userId);
            return eventOutDto;
        } else {
            log.error("");
            throw new EntityNotFoundException("Событие с таким id не найдено");
        }
    }
}

package com.example.explore_with_me.service;

import com.example.explore_with_me.dto.EventInDto;
import com.example.explore_with_me.dto.EventOutDto;
import com.example.explore_with_me.exception.EntityNotFound;
import com.example.explore_with_me.model.Event;
import com.example.explore_with_me.repositories.CategoryRepository;
import com.example.explore_with_me.repositories.EventRepositories;
import com.example.explore_with_me.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

import static com.example.explore_with_me.mapper.EventMapper.fromDto;
import static com.example.explore_with_me.mapper.EventMapper.toDto;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventService {
    private final EventRepositories eventRepositories;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public EventOutDto create(Integer userId, EventInDto eventInDto) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Отсутствует userId");
        }
        if (userRepository.existsById(userId)) {
            log.error("");
            throw new EntityNotFound("Пользователь с таким id не найден");
        }
        Event event = fromDto(eventInDto, userId);
        event.setCreateDate(LocalDateTime.now());
        event.setInitiator(userRepository.findById(userId).get());
        event.setCategory(categoryRepository.findById(event.getCategory().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST)));

        return toDto(event);
    }
}

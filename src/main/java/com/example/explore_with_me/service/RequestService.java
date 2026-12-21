package com.example.explore_with_me.service;

import com.example.explore_with_me.dto.EventOutDto;
import com.example.explore_with_me.exception.EntityNotFoundException;
import com.example.explore_with_me.model.*;
import com.example.explore_with_me.repositories.EventRepository;
import com.example.explore_with_me.repositories.RequestRepository;
import com.example.explore_with_me.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class RequestService {
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final RequestRepository requestRepository;

    public EventOutDto create(Integer userId, Integer eventId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь с таким id не найден"));
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new EntityNotFoundException("Событие с таким id не найдено"));
        Request request = requestRepository.findByRegister_IdAndEvent_Id(userId, eventId);
        int countConfirmedRequests = requestRepository.findByEvent_IdAndRequestStatus(eventId, RequestStatus.CONFIRMED).size();

        if (event.getStatus() != EventStatus.PUBLISHED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Событие не опубликовано");
        }

        if (requestRepository.existsByRegister_IdAndEvent_Id(userId, eventId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ошибка. Заявка создана ранее");
        }

        if (event.getInitiator().getId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ошибка. Автор события не может отправлять заявку");
        }

        if (event.getMembersLimit() - countConfirmedRequests <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ошибка, превышено количество заявок");
        }

        if (event.getRequestModeration()) {
            request.setRequestStatus(RequestStatus.PENDING);
        } else {
            request.setRequestStatus(RequestStatus.CONFIRMED);
        }

        request.setCreatedAt(LocalDateTime.now());
        request.setRequester(user);
        request.setEvent(event);
        requestRepository.save(request);
        log.info("RequestService: "); //todo

        return EventOutDto.builder().build();
    }
}

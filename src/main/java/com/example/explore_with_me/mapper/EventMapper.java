package com.example.explore_with_me.mapper;

import com.example.explore_with_me.dto.CategoryOutDto;
import com.example.explore_with_me.dto.EventInDto;
import com.example.explore_with_me.dto.EventOutDto;
import com.example.explore_with_me.dto.UserOutDto;
import com.example.explore_with_me.model.Category;
import com.example.explore_with_me.model.Event;
import com.example.explore_with_me.model.User;
import lombok.experimental.UtilityClass;

import java.util.List;

@UtilityClass
public class EventMapper {
    public static Event fromDto(EventInDto dto, Integer userId) {
        return Event.builder()
                .name(dto.getName())
                .annotation(dto.getAnnotation())
                .description(dto.getDescription())
                .place(dto.getPlace())
                .paid(dto.getPaid())
                .requestModeration(dto.getRequestModeration())
                .membersLimit(dto.getMembersLimit())
                .eventDate(dto.getEventDate())
                .build();
    }

    public static EventOutDto toDto(Event event) {
        User initiator = event.getInitiator();
        Category category = event.getCategory();

        return EventOutDto.builder()
                .id(event.getId())
                .name(event.getName())
                .annotation(event.getAnnotation())
                .description(event.getDescription())
                .place(event.getPlace())
                .paid(event.getPaid())
                .requestModeration(event.getRequestModeration())
                .membersLimit(event.getMembersLimit())
                .views(event.getViews())
                .requestStatus(event.getRequestStatus())
                .createDate(event.getCreateDate())
                .publishedDate(event.getPublishedDate())
                .eventDate(event.getEventDate())
                .initiator(UserOutDto.builder()
                        .id(initiator.getId())
                        .name(initiator.getName())
                        .email(initiator.getEmail())
                        .build())
                .category(CategoryOutDto.builder()
                        .id(category.getId())
                        .name(category.getName())
                        .build())
                .status(event.getStatus())
                .build();
    }

    public static List<EventOutDto> listToDto(List<Event> events) {
        return events.stream()
                .map(EventMapper::toDto)
                .toList();
    }
}

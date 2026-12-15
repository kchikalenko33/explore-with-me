package com.example.explore_with_me.dto;

import com.example.explore_with_me.model.EventStatus;
import com.example.explore_with_me.model.RequestStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EventOutDto {
    Integer id;
    String name;
    String annotation;
    String description;
    String place;
    Boolean paid;
    Boolean requestModeration;
    Integer membersLimit;
    Integer views;
    RequestStatus requestStatus;
    LocalDateTime createDate;
    LocalDateTime publishedDate;
    LocalDateTime eventDate;
    UserOutDto initiator;
    CategoryOutDto category;
    EventStatus status;
}

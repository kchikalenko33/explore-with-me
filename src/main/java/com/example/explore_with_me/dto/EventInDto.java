package com.example.explore_with_me.dto;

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
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EventInDto {
    String name;
    String annotation;
    String description;
    String place;
    Boolean paid;
    Integer membersLimit;
    LocalDateTime eventDate;
    Integer categoryId;
    Boolean requestModeration = false;
}

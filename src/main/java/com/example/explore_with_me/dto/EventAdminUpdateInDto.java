package com.example.explore_with_me.dto;

import com.example.explore_with_me.model.State;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EventAdminUpdateInDto {
    String name;
    String annotation;
    String description;
    String place;
    Boolean paid;
    Integer membersLimit;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime eventDate;
    Integer categoryId;
    Boolean requestModeration;
    State stateAction;
}

package com.example.explore_with_me.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    @Column(nullable = false)
    String name;
    @Column
    String annotation;
    @Column(nullable = false)
    String description;
    @Column(nullable = false)
    String place;
    @Column(nullable = false)
    Boolean paid;
    @Column(nullable = false)
    Integer membersLimit;
    @Column(nullable = false)
    Integer views;
    @Column(nullable = false)
    RequestStatus requestStatus;
    @Column(nullable = false)
    LocalDateTime createDate;
    LocalDateTime publishedDate;
    @Column(nullable = false)
    LocalDateTime eventDate;
    @ManyToOne
    @JoinColumn(name = "initiator_id", nullable = false)
    User initiator;
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    Category category;
    @ManyToMany
    @JoinTable(name = "compilations_events",
            joinColumns = @JoinColumn(name = "event_id"),
            inverseJoinColumns = @JoinColumn(name = "compilation_id"))
    List<Compilation> compilations;
    @Column(nullable = false)
    EventStatus status;
    @Column(nullable = false)
    Boolean requestModeration;
}

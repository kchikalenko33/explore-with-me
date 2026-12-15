package com.example.explore_with_me.repositories;

import com.example.explore_with_me.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepositories extends JpaRepository<Event, Integer> {

}

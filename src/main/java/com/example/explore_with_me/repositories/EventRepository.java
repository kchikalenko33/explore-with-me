package com.example.explore_with_me.repositories;

import com.example.explore_with_me.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Integer> {
    @Query(value = """ 
            SELECT e.* FROM events e
            WHERE initiator_id = :userId
            ORDER BY e.id
            LIMIT :size OFFSET :from
            """, nativeQuery = true)
    List<Event> findUserEvents(@Param("userId") Integer userId,
                               @Param("from") int from,
                               @Param("size") int size);
}

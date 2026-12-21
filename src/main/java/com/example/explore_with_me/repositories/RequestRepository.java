package com.example.explore_with_me.repositories;

import com.example.explore_with_me.model.Request;
import com.example.explore_with_me.model.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RequestRepository extends JpaRepository<Request, Integer> {

    boolean existsByRegister_IdAndEvent_Id(Integer userId, Integer eventId);

    List<Request> findByEvent_IdAndRequestStatus(Integer eventId, RequestStatus status);

    Request findByRegister_IdAndEvent_Id(Integer userId, Integer eventId);
}

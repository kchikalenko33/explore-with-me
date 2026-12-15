package com.example.explore_with_me.repositories;

import com.example.explore_with_me.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}

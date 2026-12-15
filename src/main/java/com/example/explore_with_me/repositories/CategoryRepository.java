package com.example.explore_with_me.repositories;

import com.example.explore_with_me.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}

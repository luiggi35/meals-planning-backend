package com.dyma.meals_planning.data.meal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MealRepository extends JpaRepository<MealEntity, Long> {
    Optional<MealEntity> findByNameIgnoreCase(String name);
}

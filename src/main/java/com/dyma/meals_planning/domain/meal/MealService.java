package com.dyma.meals_planning.domain.meal;

import com.dyma.meals_planning.presentation.meal.dto.CreateMealRequest;
import com.dyma.meals_planning.presentation.meal.dto.UpdateMealRequest;

import java.util.List;

public interface MealService {
    List<Meal> getAllMeals();

    Meal getMealByName(String name);

    Meal getMealById(Long id);

    void createMeal(CreateMealRequest createMealRequest);

    void deleteMeal(String name);

    Meal updateMeal(Long id, UpdateMealRequest updateMealRequest);
}

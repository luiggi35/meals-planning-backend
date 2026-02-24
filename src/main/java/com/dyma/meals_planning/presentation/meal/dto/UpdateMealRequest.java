package com.dyma.meals_planning.presentation.meal.dto;

import com.dyma.meals_planning.Difficulty;
import jakarta.validation.constraints.*;

public record UpdateMealRequest(String name,
                                String description,
                                @PositiveOrZero(message = "Preparation time must be >= 0") Integer preparationTime,
                                @PositiveOrZero(message = "Cooking time must be >= 0") Integer cookingTime,
                                @Positive(message = "Servings must be > 0") Integer servings, Difficulty difficulty,
                                Boolean favorite) {
}

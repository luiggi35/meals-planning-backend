package com.dyma.meals_planning.presentation.meal.dto;

import com.dyma.meals_planning.Difficulty;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record MealResponse(@NotBlank @NotNull Long id, @NotBlank @NotNull String name, @NotBlank String description,
                           @PositiveOrZero Integer preparationTime, @PositiveOrZero Integer cookingTime,
                           @Positive Integer servings, Difficulty difficulty, boolean favorite,
                           @PastOrPresent @NotNull LocalDateTime createdAt,
                           @PastOrPresent LocalDateTime updatedAt) {
}

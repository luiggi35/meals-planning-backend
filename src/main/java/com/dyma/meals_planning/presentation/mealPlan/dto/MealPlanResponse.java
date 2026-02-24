package com.dyma.meals_planning.presentation.mealPlan.dto;

import com.dyma.meals_planning.MealTime;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDateTime;

public record MealPlanResponse(@NotNull @NotBlank Long id, @NotNull @NotBlank Long mealId,
                               @NotNull @PastOrPresent LocalDateTime date, @NotNull MealTime mealTime) {
}

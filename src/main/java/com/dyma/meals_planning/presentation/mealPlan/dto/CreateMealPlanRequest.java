package com.dyma.meals_planning.presentation.mealPlan.dto;

import com.dyma.meals_planning.MealTime;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDateTime;

public record CreateMealPlanRequest(@NotNull @PastOrPresent LocalDateTime date, @NotNull @NotBlank Long mealId, @NotNull MealTime mealTime) {
}

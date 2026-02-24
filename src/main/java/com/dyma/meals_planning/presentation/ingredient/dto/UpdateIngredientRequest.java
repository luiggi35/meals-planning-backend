package com.dyma.meals_planning.presentation.ingredient.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateIngredientRequest(@NotNull @NotBlank Long id, @NotNull @NotBlank String name) {
}

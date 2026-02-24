package com.dyma.meals_planning.domain.ingredient;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record Ingredient(Long id, @NotNull @NotBlank String name) {
}

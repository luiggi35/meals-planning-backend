package com.dyma.meals_planning.domain.meal;

import com.dyma.meals_planning.Difficulty;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record Meal(Long id, @NotBlank @NotNull String name, @NotBlank String description,
                   @PositiveOrZero Integer preparationTime, @PositiveOrZero Integer cookingTime,
                   @Positive Integer servings, Difficulty difficulty, boolean favorite,
                   @PastOrPresent @NotNull LocalDateTime createdAt,
                   @PastOrPresent LocalDateTime updatedAt) {

    public Meal update(String name, String description, Integer preparationTime, Integer cookingTime, Integer servings, Difficulty difficulty, boolean favorite) {
        return new Meal(this.id, name != null ? name : this.name, description != null ? description : this.description,
                preparationTime != null && preparationTime >= 0 ? preparationTime : this.preparationTime,
                cookingTime != null && cookingTime >= 0 ? cookingTime : this.cookingTime,
                servings != null && servings > 0 ? servings : this.servings,
                difficulty != null ? difficulty : this.difficulty,
                favorite,
                this.createdAt,
                LocalDateTime.now());
    }


}

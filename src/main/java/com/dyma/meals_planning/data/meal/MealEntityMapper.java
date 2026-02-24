package com.dyma.meals_planning.data.meal;

import com.dyma.meals_planning.domain.meal.Meal;
import org.springframework.stereotype.Component;

@Component
public class MealEntityMapper {

    public Meal toDomain(MealEntity mealEntity) {
        return new Meal(mealEntity.getId(), mealEntity.getName(), mealEntity.getDescription(), mealEntity.getPreparationTime(), mealEntity.getCookingTime(), mealEntity.getServings(), mealEntity.getDifficulty(), mealEntity.isFavorite(), mealEntity.getCreatedAt(), mealEntity.getUpdatedAt());
    }

    public MealEntity toEntity(Meal meal) {
        return new MealEntity(meal.name(), meal.description(), meal.preparationTime(), meal.cookingTime(), meal.servings(), meal.difficulty(), meal.favorite(), meal.createdAt(), meal.updatedAt());
    }
}

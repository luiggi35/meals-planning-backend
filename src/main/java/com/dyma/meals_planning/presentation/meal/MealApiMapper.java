package com.dyma.meals_planning.presentation.meal;

import com.dyma.meals_planning.domain.meal.Meal;
import com.dyma.meals_planning.presentation.meal.dto.CreateMealRequest;
import com.dyma.meals_planning.presentation.meal.dto.MealResponse;
import com.dyma.meals_planning.presentation.meal.dto.UpdateMealRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class MealApiMapper {

    public Meal fromCreateRequest(CreateMealRequest createMealRequest) {
        return new Meal(null, createMealRequest.name(), createMealRequest.description(), createMealRequest.preparationTime(), createMealRequest.cookingTime(), createMealRequest.servings(), createMealRequest.difficulty(), createMealRequest.favorite(), createMealRequest.createdAt(), createMealRequest.updatedAt());
    }

    public MealResponse toResponse(Meal meal) {
        return new MealResponse(meal.id(), meal.name(), meal.description(), meal.preparationTime(), meal.cookingTime(), meal.servings(), meal.difficulty(), meal.favorite(), meal.createdAt(), meal.updatedAt());
    }

    public Meal fromResponse(MealResponse mealResponse) {
        return new Meal(mealResponse.id(), mealResponse.name(), mealResponse.description(), mealResponse.preparationTime(), mealResponse.cookingTime(), mealResponse.servings(), mealResponse.difficulty(), mealResponse.favorite(), mealResponse.createdAt(), mealResponse.updatedAt());
    }

    public Meal fromUpdatedRequest(UpdateMealRequest updateMealRequest) {
        return new Meal(
                null,
                updateMealRequest.name(),
                updateMealRequest.description(),
                updateMealRequest.preparationTime(),
                updateMealRequest.cookingTime(),
                updateMealRequest.servings(),
                updateMealRequest.difficulty(),
                updateMealRequest.favorite(),
                null,
                LocalDateTime.now()
        );
    }
}

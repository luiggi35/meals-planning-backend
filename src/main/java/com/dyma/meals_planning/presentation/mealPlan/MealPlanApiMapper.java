package com.dyma.meals_planning.presentation.mealPlan;

import com.dyma.meals_planning.domain.mealPlan.MealPlan;
import com.dyma.meals_planning.presentation.mealPlan.dto.CreateMealPlanRequest;
import com.dyma.meals_planning.presentation.mealPlan.dto.MealPlanResponse;
import org.springframework.stereotype.Component;

@Component
public class MealPlanApiMapper {

    public MealPlan fromCreateMealPlanRequest(CreateMealPlanRequest createMealPlanRequest) {
        return new MealPlan(null, createMealPlanRequest.mealId(), createMealPlanRequest.date(), createMealPlanRequest.mealTime());
    }

    public MealPlanResponse toResponse(MealPlan mealPlan) {
        return new MealPlanResponse(mealPlan.id(), mealPlan.mealId(), mealPlan.date(), mealPlan.mealTime());
    }
}

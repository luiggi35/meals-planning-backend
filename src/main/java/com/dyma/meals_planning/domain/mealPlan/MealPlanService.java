package com.dyma.meals_planning.domain.mealPlan;

import com.dyma.meals_planning.presentation.mealPlan.dto.CreateMealPlanRequest;

import java.util.List;

public interface MealPlanService {

    public List<MealPlan> getAllMealPlans();

    public MealPlan getMealPlanById(Long id);

    public MealPlan createMealPlan(CreateMealPlanRequest createMealPlanRequest);
}

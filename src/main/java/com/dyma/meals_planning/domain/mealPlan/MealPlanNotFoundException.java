package com.dyma.meals_planning.domain.mealPlan;

import java.text.MessageFormat;

public class MealPlanNotFoundException extends RuntimeException {
    public MealPlanNotFoundException(String message) {
        super(message);
    }

    public MealPlanNotFoundException(Long id){
        super(MessageFormat.format("MealPlan with id {0} could not be found", id));
    }
}

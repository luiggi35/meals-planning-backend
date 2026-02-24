package com.dyma.meals_planning.presentation.mealPlan;

import com.dyma.meals_planning.Error;
import com.dyma.meals_planning.domain.mealPlan.MealPlanNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MealPlanControllerAdvice {

    @ExceptionHandler(MealPlanNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public com.dyma.meals_planning.Error handleNotFoundElementException(MealPlanNotFoundException ex) {
        return new Error(ex.getMessage());
    }

}

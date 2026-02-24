package com.dyma.meals_planning.presentation.ingredient;

import com.dyma.meals_planning.Error;
import com.dyma.meals_planning.domain.ingredient.IngredientNotFoundException;
import com.dyma.meals_planning.domain.mealPlan.MealPlanNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class IngredientControllerAdvice {

    @ExceptionHandler(IngredientNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public com.dyma.meals_planning.Error handleNotFoundElementException(IngredientNotFoundException ex) {
        return new Error(ex.getMessage());
    }
}

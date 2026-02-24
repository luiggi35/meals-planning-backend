package com.dyma.meals_planning.domain.meal;

import java.text.MessageFormat;

public class MealNotFoundException extends RuntimeException {
    public MealNotFoundException(String name) {
        super(MessageFormat.format("Meal called {0} could not be found", name));
    }

    public MealNotFoundException(Long id){
        super(MessageFormat.format("Meal with id {0} could not be found", id));
    }
}

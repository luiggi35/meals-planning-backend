package com.dyma.meals_planning.domain.ingredient;

import java.text.MessageFormat;

public class IngredientNotFoundException extends RuntimeException {
    public IngredientNotFoundException(String message) {
        super(message);
    }

    public IngredientNotFoundException(Long id){
        super(MessageFormat.format("Ingredient with id {0} could not be found", id));
    }
}

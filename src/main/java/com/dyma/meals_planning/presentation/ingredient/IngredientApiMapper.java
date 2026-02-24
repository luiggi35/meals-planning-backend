package com.dyma.meals_planning.presentation.ingredient;

import com.dyma.meals_planning.domain.ingredient.Ingredient;
import com.dyma.meals_planning.presentation.ingredient.dto.CreateIngredientRequest;
import com.dyma.meals_planning.presentation.ingredient.dto.IngredientResponse;
import com.dyma.meals_planning.presentation.ingredient.dto.UpdateIngredientRequest;
import org.springframework.stereotype.Component;

@Component
public class IngredientApiMapper {

    public Ingredient fromCreateIngredientRequest(CreateIngredientRequest createIngredientRequest){
        return new Ingredient(null, createIngredientRequest.name());
    }

    public Ingredient fromUpdateIngredientRequest(UpdateIngredientRequest updateIngredientRequest){
        return new Ingredient(updateIngredientRequest.id(), updateIngredientRequest.name());
    }

    public IngredientResponse toResponse(Ingredient ingredient){
        return new IngredientResponse(ingredient.id(), ingredient.name());
    }
}

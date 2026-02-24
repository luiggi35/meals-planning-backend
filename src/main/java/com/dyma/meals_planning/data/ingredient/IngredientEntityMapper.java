package com.dyma.meals_planning.data.ingredient;

import com.dyma.meals_planning.domain.ingredient.Ingredient;
import org.springframework.stereotype.Component;

@Component
public class IngredientEntityMapper {

    public Ingredient toDomain(IngredientEntity ingredientEntity){
        return new Ingredient(ingredientEntity.getId(), ingredientEntity.getName());
    }

    public IngredientEntity toEntity(Ingredient ingredient){
        return new IngredientEntity(ingredient.name());
    }
}

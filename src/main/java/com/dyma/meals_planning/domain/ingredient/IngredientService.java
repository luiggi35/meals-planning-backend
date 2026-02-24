package com.dyma.meals_planning.domain.ingredient;

import com.dyma.meals_planning.presentation.ingredient.dto.CreateIngredientRequest;
import com.dyma.meals_planning.presentation.ingredient.dto.UpdateIngredientRequest;

import java.util.List;

public interface IngredientService {

    public List<Ingredient> getAllIngredients();

    public Ingredient getIngredientById(Long id);

    public Ingredient createIngredient(CreateIngredientRequest createIngredientRequest);

    public Ingredient updateIngredient(Long id, UpdateIngredientRequest updateIngredientRequest);
}

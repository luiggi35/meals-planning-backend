package com.dyma.meals_planning.domain.ingredient;

import com.dyma.meals_planning.data.ingredient.IngredientEntity;
import com.dyma.meals_planning.data.ingredient.IngredientEntityMapper;
import com.dyma.meals_planning.data.ingredient.IngredientRepository;
import com.dyma.meals_planning.presentation.ingredient.IngredientApiMapper;
import com.dyma.meals_planning.presentation.ingredient.dto.CreateIngredientRequest;
import com.dyma.meals_planning.presentation.ingredient.dto.UpdateIngredientRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredientServiceImpl implements IngredientService {

    @Autowired
    private IngredientRepository ingredientRepository;
    @Autowired
    private IngredientEntityMapper ingredientEntityMapper;
    @Autowired
    private IngredientApiMapper ingredientApiMapper;

    @Override
    public List<Ingredient> getAllIngredients() {
        return ingredientRepository.findAll().stream().map((ingredientEntity -> ingredientEntityMapper.toDomain(ingredientEntity))).toList();
    }

    @Override
    public Ingredient getIngredientById(Long id) {
        return ingredientEntityMapper.toDomain(ingredientRepository.findById(id).orElseThrow(() -> new IngredientNotFoundException(id)));
    }

    @Override
    public Ingredient createIngredient(CreateIngredientRequest createIngredientRequest) {
        final Ingredient ingredient = ingredientApiMapper.fromCreateIngredientRequest(createIngredientRequest);
        final IngredientEntity ingredientEntityCreated = ingredientRepository.save(ingredientEntityMapper.toEntity(ingredient));

        return ingredientEntityMapper.toDomain(ingredientEntityCreated);
    }

    @Override
    public Ingredient updateIngredient(Long id, UpdateIngredientRequest updateIngredientRequest) {
        final Ingredient ingredient = ingredientApiMapper.fromUpdateIngredientRequest(updateIngredientRequest);
        final IngredientEntity ingredientEntity = ingredientEntityMapper.toEntity(ingredient);
        ingredientEntity.setId(id);
        final IngredientEntity ingredientEntityUpdated = ingredientRepository.save(ingredientEntity);

        return ingredientEntityMapper.toDomain(ingredientEntityUpdated);
    }
}

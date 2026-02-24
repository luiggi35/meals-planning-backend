package com.dyma.meals_planning.presentation.ingredient;

import com.dyma.meals_planning.domain.ingredient.IngredientService;
import com.dyma.meals_planning.presentation.ingredient.dto.CreateIngredientRequest;
import com.dyma.meals_planning.presentation.ingredient.dto.IngredientResponse;
import com.dyma.meals_planning.presentation.ingredient.dto.UpdateIngredientRequest;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Ingredients")
@RestController
public class IngredientController {

    @Autowired
    private IngredientService ingredientService;
    @Autowired
    private IngredientApiMapper ingredientApiMapper;

    @GetMapping("/ingredients")
    public List<IngredientResponse> getAllIngredients() {
        return ingredientService.getAllIngredients().stream().map((ingredient -> ingredientApiMapper.toResponse(ingredient))).toList();
    }

    @PostMapping("/ingredients")
    public IngredientResponse createIngredient(@RequestBody CreateIngredientRequest createIngredientRequest) {
        return ingredientApiMapper.toResponse(ingredientService.createIngredient(createIngredientRequest));
    }

    @GetMapping("/ingredients/{id}")
    public IngredientResponse getIngredientById(@PathVariable(name = "id") Long id) {
        return ingredientApiMapper.toResponse(ingredientService.getIngredientById(id));
    }

    @PutMapping("/ingredients/{id}")
    public IngredientResponse updateIngredient(@PathVariable(name = "id") Long id, @RequestBody UpdateIngredientRequest updateIngredientRequest) {
        return ingredientApiMapper.toResponse(ingredientService.updateIngredient(id, updateIngredientRequest));
    }
}

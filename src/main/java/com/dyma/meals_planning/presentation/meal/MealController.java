package com.dyma.meals_planning.presentation.meal;

import com.dyma.meals_planning.Error;
import com.dyma.meals_planning.domain.meal.Meal;
import com.dyma.meals_planning.domain.meal.MealService;
import com.dyma.meals_planning.presentation.meal.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Meals API")
@RestController
public class MealController {

    @Autowired
    private MealService mealService;

    @Autowired
    private MealApiMapper mealApiMapper;

    @Operation(summary = "Finds all meals", description = "Finds all meals")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Meals List", content = {@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = Meal.class)))})})
    @GetMapping("/meals")
    public List<MealResponse> getAllMeals() {
        final List<Meal> allMealsFromDomain = mealService.getAllMeals();
        return allMealsFromDomain.stream().map((meal -> mealApiMapper.toResponse(meal))).toList();
    }

   /* @Operation(summary = "Find meal by name", description = "Finds meal by name")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Meal", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Meal.class))}), @ApiResponse(responseCode = "404", description = "Meal Not Found", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Error.class))})})
    @GetMapping("/meals/{name}")
    public MealResponse getMealByName(@PathVariable(name = "name") String name) {
        final Meal mealFromDomain = mealService.getMealByName(name);
        return mealApiMapper.toResponse(mealFromDomain);
    }*/

    @Operation(summary = "Find meal by id", description = "Finds meal by id")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Meal", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Meal.class))}), @ApiResponse(responseCode = "404", description = "Meal Not Found", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Error.class))})})
    @GetMapping("/meals/{id}")
    public MealResponse getMealById(@PathVariable(name = "id") Long id) {
        final Meal mealFromDomain = mealService.getMealById(id);
        return mealApiMapper.toResponse(mealFromDomain);
    }

    @Operation(summary = "Create meal", description = "Create meal")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Meal", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Meal.class))})})
    @PostMapping("/meals")
    public void createMeal(@RequestBody @Valid CreateMealRequest createMealRequest) {
        mealService.createMeal(createMealRequest);
    }

    @PutMapping("/meals/{id}")
    public MealResponse updateMeal(@PathVariable(name = "id") Long id, @RequestBody UpdateMealRequest updateMealRequest) {
        Meal updatedMeal = mealService.updateMeal(id, updateMealRequest);

        return mealApiMapper.toResponse(updatedMeal);

    }
}

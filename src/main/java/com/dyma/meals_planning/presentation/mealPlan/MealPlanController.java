package com.dyma.meals_planning.presentation.mealPlan;

import com.dyma.meals_planning.domain.mealPlan.MealPlan;
import com.dyma.meals_planning.domain.mealPlan.MealPlanService;
import com.dyma.meals_planning.presentation.mealPlan.dto.CreateMealPlanRequest;
import com.dyma.meals_planning.presentation.mealPlan.dto.MealPlanResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Meal Plan API")
@RestController
public class MealPlanController {

    @Autowired
    private MealPlanService mealPlanService;
    @Autowired
    private MealPlanApiMapper mealPlanApiMapper;

    @GetMapping("/mealPlans/{id}")
    public MealPlanResponse getMealPlanById(@PathVariable(name = "id") Long id) {
        final MealPlan mealPlan = mealPlanService.getMealPlanById(id);
        return mealPlanApiMapper.toResponse(mealPlan);
    }

    @PostMapping("/mealPlans")
    public MealPlanResponse createMealPlan(@RequestBody CreateMealPlanRequest createMealPlanRequest) {
        final MealPlan mealPlan = mealPlanService.createMealPlan(createMealPlanRequest);

        return mealPlanApiMapper.toResponse(mealPlan);
    }

    @GetMapping("/mealPlans")
    public List<MealPlanResponse> getAllMealPlans() {
        final List<MealPlan> listOfAllMealPlans = mealPlanService.getAllMealPlans();

        return listOfAllMealPlans.stream().map((mealPlan -> mealPlanApiMapper.toResponse(mealPlan))).toList();
    }
}

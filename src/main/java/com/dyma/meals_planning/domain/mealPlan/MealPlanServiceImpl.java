package com.dyma.meals_planning.domain.mealPlan;

import com.dyma.meals_planning.data.mealPlan.MealPlanEntity;
import com.dyma.meals_planning.data.mealPlan.MealPlanEntityMapper;
import com.dyma.meals_planning.data.mealPlan.MealPlanRepository;
import com.dyma.meals_planning.presentation.mealPlan.MealPlanApiMapper;
import com.dyma.meals_planning.presentation.mealPlan.dto.CreateMealPlanRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MealPlanServiceImpl implements MealPlanService {

    @Autowired
    private MealPlanRepository mealPlanRepository;
    @Autowired
    private MealPlanEntityMapper mealPlanEntityMapper;
    @Autowired
    private MealPlanApiMapper mealPlanApiMapper;

    @Override
    public List<MealPlan> getAllMealPlans() {
        return mealPlanRepository.findAll().stream().map((mealPlanEntity -> mealPlanEntityMapper.toDomain(mealPlanEntity))).toList();
    }

    @Override
    public MealPlan getMealPlanById(Long id) {
        return mealPlanEntityMapper.toDomain(mealPlanRepository.findById(id).orElseThrow(() -> new MealPlanNotFoundException(id)));
    }

    @Override
    public MealPlan createMealPlan(CreateMealPlanRequest createMealPlanRequest) {
        final MealPlan mealPlan = mealPlanApiMapper.fromCreateMealPlanRequest(createMealPlanRequest);
        final MealPlanEntity mealPlanEntity = mealPlanEntityMapper.toEntity(mealPlan);
        final MealPlanEntity mealPlanEntityCreated = mealPlanRepository.save(mealPlanEntityMapper.toEntity(mealPlan));

        return mealPlanEntityMapper.toDomain(mealPlanEntityCreated);
    }
}

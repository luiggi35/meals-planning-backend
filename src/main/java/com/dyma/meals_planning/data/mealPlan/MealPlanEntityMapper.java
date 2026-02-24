package com.dyma.meals_planning.data.mealPlan;

import com.dyma.meals_planning.data.meal.MealRepository;
import com.dyma.meals_planning.data.meal.MealEntity;
import com.dyma.meals_planning.domain.mealPlan.MealPlan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MealPlanEntityMapper {

    @Autowired
    private MealRepository mealRepository;

    public MealPlanEntity toEntity(MealPlan mealPlan){
        final MealEntity mealEntity = mealRepository.getReferenceById(mealPlan.mealId());

        return new MealPlanEntity(mealEntity, mealPlan.date(), mealPlan.mealTime());
    }

    public MealPlan toDomain(MealPlanEntity mealPlanEntity){
        return new MealPlan(mealPlanEntity.getId(), mealPlanEntity.getMealEntity().getId(), mealPlanEntity.getDate(), mealPlanEntity.getMealTime());
    }


}

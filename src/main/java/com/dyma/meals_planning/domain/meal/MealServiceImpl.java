package com.dyma.meals_planning.domain.meal;

import com.dyma.meals_planning.data.meal.MealEntity;
import com.dyma.meals_planning.data.meal.MealEntityMapper;
import com.dyma.meals_planning.data.meal.MealRepository;
import com.dyma.meals_planning.presentation.meal.MealApiMapper;
import com.dyma.meals_planning.presentation.meal.dto.CreateMealRequest;
import com.dyma.meals_planning.presentation.meal.dto.UpdateMealRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MealServiceImpl implements MealService {

    @Autowired
    private MealRepository mealRepository;
    @Autowired
    private MealEntityMapper mealEntityMapper;
    @Autowired
    private MealApiMapper mealApiMapper;

    @Override
    public List<Meal> getAllMeals() {
        return mealRepository.findAll().stream().map((mealEntity -> mealEntityMapper.toDomain(mealEntity))).toList();
    }

    @Override
    public Meal getMealByName(String name) {
        return mealEntityMapper.toDomain(mealRepository.findByNameIgnoreCase(name).orElseThrow(() -> new MealNotFoundException(name)));
    }

    @Override
    public Meal getMealById(Long id) {
        return mealEntityMapper.toDomain(mealRepository.findById(id).orElseThrow(() -> new MealNotFoundException(id)));
    }

    @Override
    public void createMeal(CreateMealRequest createMealRequest) {
        final Meal createdMeal = mealApiMapper.fromCreateRequest(createMealRequest);
        mealRepository.save(mealEntityMapper.toEntity(createdMeal));
    }

    @Override
    public void deleteMeal(String name) {

    }

    @Override
    public Meal updateMeal(Long id, UpdateMealRequest updateMealRequest) {
        final Meal existingMeal = getMealById(id);
        Meal updatedMealRequestToDomain = mealApiMapper.fromUpdatedRequest(updateMealRequest);
        final Meal newMeal = existingMeal.update(updatedMealRequestToDomain.name(), updatedMealRequestToDomain.description(), updatedMealRequestToDomain.preparationTime(), updatedMealRequestToDomain.cookingTime(), updatedMealRequestToDomain.servings(), updatedMealRequestToDomain.difficulty(), updatedMealRequestToDomain.favorite());
        final MealEntity mealEntity = mealEntityMapper.toEntity(newMeal);
        mealEntity.setId(id);
        return mealEntityMapper.toDomain(mealRepository.save(mealEntity));
    }
}

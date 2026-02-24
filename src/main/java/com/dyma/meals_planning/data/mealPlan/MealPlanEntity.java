package com.dyma.meals_planning.data.mealPlan;

import com.dyma.meals_planning.MealTime;
import com.dyma.meals_planning.data.meal.MealEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "mealPlan")
public class MealPlanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "meal_id")
    private MealEntity mealEntity;

    @Column(name = "date")
    private LocalDateTime date;

    @Column(name = "meal_time")
    private MealTime mealTime;

    public MealPlanEntity() {
    }

    public MealPlanEntity(MealEntity mealEntity, LocalDateTime date, MealTime mealTime) {
        this.mealEntity = mealEntity;
        this.date = date;
        this.mealTime = mealTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MealEntity getMealEntity() {
        return mealEntity;
    }

    public void setMealEntity(MealEntity mealEntity) {
        this.mealEntity = mealEntity;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public MealTime getMealTime() {
        return mealTime;
    }

    public void setMealTime(MealTime mealTime) {
        this.mealTime = mealTime;
    }
}

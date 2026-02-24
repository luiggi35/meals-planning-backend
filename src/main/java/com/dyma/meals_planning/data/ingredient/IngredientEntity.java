package com.dyma.meals_planning.data.ingredient;

import jakarta.persistence.*;


@Entity
@Table(name = "ingredient")
public class IngredientEntity {

    @Id()
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    public IngredientEntity(){

    }

    public IngredientEntity(String name){
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id){
        if(id != null){
            this.id = id;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

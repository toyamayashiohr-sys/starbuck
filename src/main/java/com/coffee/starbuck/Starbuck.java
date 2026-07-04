package com.coffee.starbuck;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class Starbuck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String ingredient;

    public Starbuck() {}

    public Starbuck(Integer id, String name, String ingredient) {
        id = id;
        this.name = name;
        this.ingredient = ingredient;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIngredient() {
        return ingredient;
    }

    public void setIngredient(String ingredient) {
        this.ingredient = ingredient;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Starbuck starbuck = (Starbuck) o;
        return Objects.equals(id, starbuck.id) && Objects.equals(name, starbuck.name) && Objects.equals(ingredient, starbuck.ingredient);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, ingredient);
    }
}

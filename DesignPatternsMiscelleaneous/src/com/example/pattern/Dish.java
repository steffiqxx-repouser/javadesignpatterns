package com.example.pattern;

import java.util.Objects;

public record Dish(String name, Cuisine cuisine) {
    public Dish {
        Objects.requireNonNull(name);
        Objects.requireNonNull(cuisine);
    }
}

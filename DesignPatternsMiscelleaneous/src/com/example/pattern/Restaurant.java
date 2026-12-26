package com.example.pattern;

import java.util.Collections;
import java.util.Set;

public abstract class Restaurant {
    private final String name;
    private final Cuisine cuisine;
    private final Set<Dish> menu;

    protected Restaurant(String name, Cuisine cuisine, Set<Dish> menu) {
        this.name = name;
        this.cuisine = cuisine;
        this.menu = Collections.unmodifiableSet(menu);
    }

    public String name() {
        return name;
    }

    public Cuisine cuisine() {
        return cuisine;
    }

    public boolean serves(Dish dish) {
        return menu.contains(dish);
    }

    public boolean waiterAnswer(Dish dish) {
        boolean available = serves(dish);
        System.out.println(name + " waiter: " + (available ? "Yes, we serve " + dish.name() + "." : "No, we do not serve " + dish.name() + "."));
        return available;
    }
}

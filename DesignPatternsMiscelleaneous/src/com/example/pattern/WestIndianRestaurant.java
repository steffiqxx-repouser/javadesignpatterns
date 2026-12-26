package com.example.pattern;

import java.util.Set;

public class WestIndianRestaurant extends Restaurant {
    public WestIndianRestaurant() {
        super("West Indian Restaurant", Cuisine.WEST_INDIAN, Set.of(
                new Dish("Dhokla", Cuisine.WEST_INDIAN),
                new Dish("Pav Bhaji", Cuisine.WEST_INDIAN)));
    }
}

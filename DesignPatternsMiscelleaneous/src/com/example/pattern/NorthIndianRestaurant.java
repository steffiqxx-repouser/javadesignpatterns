package com.example.pattern;

import java.util.Set;

public class NorthIndianRestaurant extends Restaurant {
    public NorthIndianRestaurant() {
        super("North Indian Restaurant", Cuisine.NORTH_INDIAN, Set.of(
                new Dish("Paneer Butter Masala", Cuisine.NORTH_INDIAN),
                new Dish("Chole Bhature", Cuisine.NORTH_INDIAN)));
    }
}

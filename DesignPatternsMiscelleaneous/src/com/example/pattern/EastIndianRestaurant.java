package com.example.pattern;

import java.util.Set;

public class EastIndianRestaurant extends Restaurant {
    public EastIndianRestaurant() {
        super("East Indian Restaurant", Cuisine.EAST_INDIAN, Set.of(
                new Dish("Machher Jhol", Cuisine.EAST_INDIAN),
                new Dish("Litti Chokha", Cuisine.EAST_INDIAN)));
    }
}

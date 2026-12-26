package com.example.pattern;

import java.util.Set;

public class SouthIndianRestaurant extends Restaurant {
    public SouthIndianRestaurant() {
        super("South Indian Restaurant", Cuisine.SOUTH_INDIAN, Set.of(
                new Dish("Ragi Mudde", Cuisine.SOUTH_INDIAN),
                new Dish("Dosa", Cuisine.SOUTH_INDIAN)));
    }
}

package com.example.pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class RestaurantTest {

    @Test
    void eachRestaurantHasItsExpectedCuisineAndMenu() {
        assertEquals(Cuisine.NORTH_INDIAN, new NorthIndianRestaurant().cuisine());
        assertEquals(Cuisine.EAST_INDIAN, new EastIndianRestaurant().cuisine());
        assertEquals(Cuisine.WEST_INDIAN, new WestIndianRestaurant().cuisine());
        assertEquals(Cuisine.SOUTH_INDIAN, new SouthIndianRestaurant().cuisine());

        assertTrue(new SouthIndianRestaurant().serves(new Dish("Ragi Mudde", Cuisine.SOUTH_INDIAN)));
        assertFalse(new NorthIndianRestaurant().serves(new Dish("Ragi Mudde", Cuisine.SOUTH_INDIAN)));
    }

    @Test
    void ownerRoutesRequestToRestaurantServingTheDish() {
        Restaurant north = new NorthIndianRestaurant();
        Restaurant south = new SouthIndianRestaurant();
        RestaurantOwner owner = new RestaurantOwner(List.of(north, south));
        Dish ragiMudde = new Dish("Ragi Mudde", Cuisine.SOUTH_INDIAN);

        Restaurant destination = owner.route(
                new Customer("North customer", Cuisine.NORTH_INDIAN), north, ragiMudde);

        assertNotNull(destination);
        assertEquals(south.name(), destination.name());
    }

    @Test
    void customerRecordsPreferredCuisine() {
        Customer customer = new Customer("Asha", Cuisine.NORTH_INDIAN);
        assertEquals("Asha", customer.name());
        assertEquals(Cuisine.NORTH_INDIAN, customer.preferredCuisine());
    }
}

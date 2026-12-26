package com.example.pattern;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Restaurant north = new NorthIndianRestaurant();
        Restaurant east = new EastIndianRestaurant();
        Restaurant west = new WestIndianRestaurant();
        Restaurant south = new SouthIndianRestaurant();
        RestaurantOwner owner = new RestaurantOwner(List.of(north, east, west, south));

        Customer customer = new Customer("A North Indian customer", Cuisine.NORTH_INDIAN);
        Dish ragiMudde = new Dish("Ragi Mudde", Cuisine.SOUTH_INDIAN);

        Restaurant destination = owner.route(customer, north, ragiMudde);

        if (destination != null) {
            System.out.println("Final destination: " + destination.name());
        }
        /*
         * Ragi Mudde is South Indian. Therefore the customer's preference and the
         * requested dish conflict: routing by dish goes to South, while a strict
         * "North Indian food only" policy should reject this dish rather than route.
         */
    }
}

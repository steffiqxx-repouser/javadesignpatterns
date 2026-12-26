package com.example.pattern;

import java.util.List;

/**
 * Mediator between an arriving customer and the separately owned restaurants.
 */
public class RestaurantOwner {
    private final List<Restaurant> restaurants;

    public RestaurantOwner(List<Restaurant> restaurants) {
        this.restaurants = List.copyOf(restaurants);
    }

    public Restaurant route(Customer customer, Restaurant enteredRestaurant, Dish requestedDish) {
        if (!enteredRestaurant.waiterAnswer(requestedDish)) {
            Restaurant dishRestaurant = restaurants.stream()
                    .filter(restaurant -> restaurant.serves(requestedDish))
                    .findFirst()
                    .orElse(null);

            if (dishRestaurant == null) {
                System.out.println("RestaurantOwner: no owned restaurant serves " + requestedDish.name() + ".");
                return null;
            }

            if (customer.preferredCuisine() != requestedDish.cuisine()) {
                System.out.println("RestaurantOwner: note - " + requestedDish.name()
                        + " is " + requestedDish.cuisine() + ", which differs from "
                        + customer.name() + "'s preference (" + customer.preferredCuisine() + ").");
            }

            System.out.println("RestaurantOwner: directing " + customer.name()
                    + " to " + dishRestaurant.name() + ".");
            return dishRestaurant;
        }

        System.out.println("RestaurantOwner: " + requestedDish.name()
                + " is available at " + enteredRestaurant.name() + ".");
        return enteredRestaurant;
    }
}

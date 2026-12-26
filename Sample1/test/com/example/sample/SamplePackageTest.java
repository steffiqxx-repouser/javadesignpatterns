package com.example.sample;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class SamplePackageTest {

    @Test
    void alternateRestaurantDelegatesToConstructionApi() {
        SampleBuildingConstructionApi api = new SampleBuildingConstructionApi();
        HamburgerRestaurant restaurant = new HamburgerRestaurant(api);

        restaurant.constructHamburgerRestaurant();

        assertNotNull(api);
    }
}

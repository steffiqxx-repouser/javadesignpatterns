package com.example.chatgptbuilderspecial;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class BuildingApiTest {

    @Test
    void builderConstructsBuildingWithWallsAndFloors() {
        SampleBuildingConstructionApi api = new SampleBuildingConstructionApi();

        Building building = api.build();
        api.addWalls();
        api.addFloors();

        assertSame(building, api.build());
        assertEquals("Bricks", building.getWalls());
        assertEquals("Concrete", building.getFloors());
    }

    @Test
    void restaurantUsesBuilderAndReturnsConstructedBuilding() {
        SampleBuildingConstructionApi api = new SampleBuildingConstructionApi();
        HamburgerRestaurant restaurant = new HamburgerRestaurant(api);

        Building building = restaurant.constructHamburgerRestaurant();

        assertEquals("Bricks", building.getWalls());
        assertEquals("Concrete", building.getFloors());
    }
}

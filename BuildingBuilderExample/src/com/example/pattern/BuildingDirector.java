package com.example.pattern;

public final class BuildingDirector {
    public Building constructInitialVersion(BuildingBuilder builder) {
        return builder
                .design("Courtyard residential building")
                .landArea(500)
                .cement(CementType.ORDINARY_PORTLAND)
                .bricks("Clay bricks")
                .plannedDays(180)
                .build();
    }
}

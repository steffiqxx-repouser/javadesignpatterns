package com.example.pattern;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class BuildingBuilder {
    private String design;
    private double landAreaSquareMeters;
    private CementType cement;
    private String bricks;
    private int plannedDays;
    private final List<String> extensions = new ArrayList<>();

    public BuildingBuilder design(String design) {
        this.design = Objects.requireNonNull(design, "design");
        return this;
    }

    public BuildingBuilder landArea(double squareMeters) {
        if (squareMeters <= 0) {
            throw new IllegalArgumentException("Land area must be positive");
        }
        this.landAreaSquareMeters = squareMeters;
        return this;
    }

    public BuildingBuilder cement(CementType cement) {
        this.cement = Objects.requireNonNull(cement, "cement");
        return this;
    }

    public BuildingBuilder bricks(String bricks) {
        this.bricks = Objects.requireNonNull(bricks, "bricks");
        return this;
    }

    public BuildingBuilder plannedDays(int plannedDays) {
        if (plannedDays <= 0) {
            throw new IllegalArgumentException("Planned days must be positive");
        }
        this.plannedDays = plannedDays;
        return this;
    }

    public BuildingBuilder addExtension(String extension) {
        extensions.add(Objects.requireNonNull(extension, "extension"));
        return this;
    }

    public Building build() {
        if (design == null || landAreaSquareMeters == 0 || cement == null
                || bricks == null || plannedDays == 0) {
            throw new IllegalStateException("Design, land area, cement, bricks, and schedule are required");
        }
        return new Building(design, landAreaSquareMeters, cement, bricks, plannedDays, extensions);
    }
}

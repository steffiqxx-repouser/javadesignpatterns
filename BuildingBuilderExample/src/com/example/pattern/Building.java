package com.example.pattern;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Building {
    private final String design;
    private final double landAreaSquareMeters;
    private final CementType cement;
    private final String bricks;
    private final int plannedDays;
    private final List<String> extensions;

    Building(String design, double landAreaSquareMeters, CementType cement,
             String bricks, int plannedDays, List<String> extensions) {
        this.design = design;
        this.landAreaSquareMeters = landAreaSquareMeters;
        this.cement = cement;
        this.bricks = bricks;
        this.plannedDays = plannedDays;
        this.extensions = Collections.unmodifiableList(new ArrayList<>(extensions));
    }

    public String getDesign() {
        return design;
    }

    public double getLandAreaSquareMeters() {
        return landAreaSquareMeters;
    }

    public CementType getCement() {
        return cement;
    }

    public String getBricks() {
        return bricks;
    }

    public int getPlannedDays() {
        return plannedDays;
    }

    public List<String> getExtensions() {
        return extensions;
    }

    @Override
    public String toString() {
        return "Building {design='" + design + "', landArea=" + landAreaSquareMeters
                + " sq m, cement=" + cement + ", bricks='" + bricks
                + "', plannedDays=" + plannedDays + ", extensions=" + extensions + "}";
    }
}

package com.example.pattern;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class RailwayTrackProject {
    private final double lengthKilometers;
    private final String origin;
    private final String destination;
    private final String routeDesign;
    private final List<SuppliedMaterial> materials;

    RailwayTrackProject(double lengthKilometers, String origin, String destination,
                        String routeDesign, List<SuppliedMaterial> materials) {
        this.lengthKilometers = lengthKilometers;
        this.origin = origin;
        this.destination = destination;
        this.routeDesign = routeDesign;
        this.materials = Collections.unmodifiableList(new ArrayList<>(materials));
    }

    public double getLengthKilometers() {
        return lengthKilometers;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public String getRouteDesign() {
        return routeDesign;
    }

    public List<SuppliedMaterial> getMaterials() {
        return materials;
    }

    @Override
    public String toString() {
        return "RailwayTrackProject {length=" + lengthKilometers
                + " km, origin='" + origin + "', destination='" + destination
                + "', routeDesign='" + routeDesign + "', materials=" + materials + "}";
    }
}

package com.example.pattern;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;

public final class RailwayTrackProjectBuilder {
    private Double lengthKilometers;
    private String origin;
    private String destination;
    private String routeDesign;
    private final List<SuppliedMaterial> materials = new ArrayList<>();

    public RailwayTrackProjectBuilder lengthKilometers(double lengthKilometers) {
        if (lengthKilometers <= 0) {
            throw new IllegalArgumentException("Track length must be positive");
        }
        this.lengthKilometers = lengthKilometers;
        return this;
    }

    public RailwayTrackProjectBuilder origin(String origin) {
        this.origin = Objects.requireNonNull(origin, "origin");
        return this;
    }

    public RailwayTrackProjectBuilder destination(String destination) {
        this.destination = Objects.requireNonNull(destination, "destination");
        return this;
    }

    public RailwayTrackProjectBuilder routeDesign(String routeDesign) {
        this.routeDesign = Objects.requireNonNull(routeDesign, "routeDesign");
        return this;
    }

    public RailwayTrackProjectBuilder addMaterial(SuppliedMaterial material) {
        materials.add(Objects.requireNonNull(material, "material"));
        return this;
    }

    public RailwayTrackProject build() {
        List<String> missing = new ArrayList<>();
        if (lengthKilometers == null) {
            missing.add("length");
        }
        if (isMissing(origin)) {
            missing.add("origin");
        }
        if (isMissing(destination)) {
            missing.add("destination");
        }
        if (isMissing(routeDesign)) {
            missing.add("route design");
        }
        if (materials.isEmpty()) {
            missing.add("supplied materials");
        }
        if (!missing.isEmpty()) {
            throw new IllegalStateException("Cannot construct railway track; missing: " + String.join(", ", missing)
                    + ". Indian Railways must provide the route and design; the contractor cannot invent them.");
        }

        EnumSet<SuppliedMaterial> uniqueMaterials = EnumSet.copyOf(materials);
        if (uniqueMaterials.size() != materials.size()) {
            throw new IllegalArgumentException("A supplied material must not be listed more than once");
        }
        return new RailwayTrackProject(lengthKilometers, origin, destination, routeDesign, materials);
    }

    private static boolean isMissing(String value) {
        return value == null || value.isBlank();
    }
}

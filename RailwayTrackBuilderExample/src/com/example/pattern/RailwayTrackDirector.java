package com.example.pattern;

public final class RailwayTrackDirector {
    public RailwayTrackProjectBuilder suppliedProjectData() {
        return new RailwayTrackProjectBuilder()
                .lengthKilometers(1750.27)
                .addMaterial(SuppliedMaterial.STEEL_RAILS)
                .addMaterial(SuppliedMaterial.COAL)
                .addMaterial(SuppliedMaterial.STONES)
                .addMaterial(SuppliedMaterial.SLEEPERS)
                .addMaterial(SuppliedMaterial.FASTENERS);
    }
}

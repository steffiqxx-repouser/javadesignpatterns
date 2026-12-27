package com.example.pattern;

public final class BuildingBuilderDemo {
    private BuildingBuilderDemo() {
    }

    public static void main(String[] args) {
        BuildingBuilder builder = new BuildingBuilder();
        new BuildingDirector().constructInitialVersion(builder);

        // Construction has started, but the selected cement is replaced at runtime.
        Building initialVersion = builder
                .cement(CementType.PORTLAND_POZZOLANA)
                .build();
        System.out.println("Initial version: " + initialVersion);

        // Expansion is decided and added only after the first version is known.
        Building expandedVersion = builder
                .addExtension("Second-floor residential wing")
                .plannedDays(230)
                .build();
        System.out.println("Expanded version: " + expandedVersion);

        if (initialVersion.getCement() != CementType.PORTLAND_POZZOLANA
                || expandedVersion.getExtensions().size() != 1) {
            throw new AssertionError("Runtime cement replacement or extension failed");
        }
    }
}

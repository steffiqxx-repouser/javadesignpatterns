package com.example.pattern;

public final class RailwayTrackDemo {
    private RailwayTrackDemo() {
    }

    public static void main(String[] args) {
        RailwayTrackProjectBuilder builder = new RailwayTrackDirector().suppliedProjectData();

        try {
            builder.build();
            throw new AssertionError("Construction must not proceed without route and design");
        } catch (IllegalStateException exception) {
            System.out.println(exception.getMessage());
        }

        // Only Indian Railways (or an authorized survey/design authority) should supply
        // these values. They are not inventable from the prompt.
        System.out.println("Known data: length=1750.27 km; supplied materials="
                + "steel rails, coal, stones, sleepers, fasteners");
        System.out.println("Not provided: origin, destination, and approved route design");
    }
}

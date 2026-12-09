package com.example.pattern;

public class LightTest {
    public static void main(String[] args) {
        testTurnOnPrintsMessage();
        testTurnOffPrintsMessage();
        System.out.println("LightTest passed");
    }

    private static void testTurnOnPrintsMessage() {
        Light light = new Light();

        String output = TestSupport.captureOutput(light::turnOn);

        TestSupport.assertEquals("Light is ON", output);
    }

    private static void testTurnOffPrintsMessage() {
        Light light = new Light();

        String output = TestSupport.captureOutput(light::turnOff);

        TestSupport.assertEquals("Light is OFF", output);
    }
}

package com.example.pattern;

public class LightOffCommandTest {
    public static void main(String[] args) {
        testExecuteTurnsLightOff();
        System.out.println("LightOffCommandTest passed");
    }

    private static void testExecuteTurnsLightOff() {
        Light light = new Light();
        LightOffCommand command = new LightOffCommand(light);

        String output = TestSupport.captureOutput(command::execute);

        TestSupport.assertEquals("Light is OFF", output);
    }
}

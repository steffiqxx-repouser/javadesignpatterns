package com.example.pattern;

public class LightOnCommandTest {
    public static void main(String[] args) {
        testExecuteTurnsLightOn();
        System.out.println("LightOnCommandTest passed");
    }

    private static void testExecuteTurnsLightOn() {
        Light light = new Light();
        LightOnCommand command = new LightOnCommand(light);

        String output = TestSupport.captureOutput(command::execute);

        TestSupport.assertEquals("Light is ON", output);
    }
}

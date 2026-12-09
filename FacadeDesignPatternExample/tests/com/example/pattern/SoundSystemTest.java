package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class SoundSystemTest {

    public static void run() {
        SoundSystem soundSystem = new SoundSystem();

        assertOutput("turnOn()", "Sound System is ON", soundSystem::turnOn);
        assertOutput("turnOff()", "Sound System is OFF", soundSystem::turnOff);
        assertOutput("setVolume()", "Volume set to 10", () -> soundSystem.setVolume(10));
        assertOutput("setVolume() with zero", "Volume set to 0", () -> soundSystem.setVolume(0));
        assertOutput("setVolume() with negative value", "Volume set to -5",
                () -> soundSystem.setVolume(-5));
    }

    private static void assertOutput(String testName, String expected, Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(captured));
            action.run();
        } finally {
            System.setOut(originalOut);
        }

        String actual = captured.toString().trim();
        PatternTestRunner.assertEquals(testName, expected, actual);
    }
}

package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class TelevisionTest {

    public static void run() {
        Television television = new Television();

        assertOutput("turnOn()", "Television is ON", television::turnOn);
        assertOutput("turnOff()", "Television is OFF", television::turnOff);
        assertOutput("setInput()", "Input set to HDMI", () -> television.setInput("HDMI"));
        assertOutput("setInput() with empty value", "Input set to", () -> television.setInput(""));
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

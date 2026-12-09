package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class HomeTheaterFacadeTest {

    public static void run() {
        testWatchMovie();
        testStopMovie();
    }

    private static void testWatchMovie() {
        String output = captureOutput(() -> new HomeTheaterFacade().watchMovie("The Matrix"));
        String[] expectedLines = {
            "Preparing home theater...",
            "Television is ON",
            "Input set to DVD",
            "DVD Player is ON",
            "Sound System is ON",
            "Volume set to 10",
            "Playing movie: The Matrix"
        };

        assertLines("watchMovie()", expectedLines, output);
    }

    private static void testStopMovie() {
        String output = captureOutput(() -> new HomeTheaterFacade().stopMovie());
        String[] expectedLines = {
            "Shutting down home theater...",
            "DVD Player is OFF",
            "Sound System is OFF",
            "Television is OFF"
        };

        assertLines("stopMovie()", expectedLines, output);
    }

    private static String captureOutput(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(captured));
            action.run();
        } finally {
            System.setOut(originalOut);
        }

        return captured.toString().trim();
    }

    private static void assertLines(String testName, String[] expected, String output) {
        String[] actual = output.isEmpty() ? new String[0] : output.split("\\r?\\n");
        PatternTestRunner.assertEquals(testName + " line count", expected.length, actual.length);

        for (int i = 0; i < expected.length; i++) {
            PatternTestRunner.assertEquals(testName + " line " + (i + 1), expected[i], actual[i]);
        }
    }
}

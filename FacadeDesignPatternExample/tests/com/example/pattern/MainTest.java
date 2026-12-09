package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class MainTest {

    public static void run() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        String output;

        try {
            System.setOut(new PrintStream(captured));
            Main.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        output = captured.toString().trim();
        String[] actual = output.split("\\r?\\n");
        String[] expected = {
            "Preparing home theater...",
            "Television is ON",
            "Input set to DVD",
            "DVD Player is ON",
            "Sound System is ON",
            "Volume set to 10",
            "Playing movie: Avengers last part",
            "----------------",
            "Shutting down home theater...",
            "DVD Player is OFF",
            "Sound System is OFF",
            "Television is OFF"
        };

        PatternTestRunner.assertEquals("Main.main() line count", expected.length, actual.length);
        for (int i = 0; i < expected.length; i++) {
            PatternTestRunner.assertEquals("Main.main() line " + (i + 1), expected[i], actual[i]);
        }
    }
}

package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class DVDPlayerTest {

    public static void run() {
        DVDPlayer dvdPlayer = new DVDPlayer();

        assertOutput("turnOn()", "DVD Player is ON", dvdPlayer::turnOn);
        assertOutput("turnOff()", "DVD Player is OFF", dvdPlayer::turnOff);
        assertOutput("playMovie()", "Playing movie: The Matrix",
                () -> dvdPlayer.playMovie("The Matrix"));
        assertOutput("playMovie() with empty title", "Playing movie:",
                () -> dvdPlayer.playMovie(""));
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

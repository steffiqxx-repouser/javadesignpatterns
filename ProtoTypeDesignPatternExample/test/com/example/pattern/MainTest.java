package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class MainTest {

    public static void main(String[] args) {
        mainPrintsOriginalAndClone();

        System.out.println("MainTest: all tests passed");
    }

    static void mainPrintsOriginalAndClone() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));
            Main.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String[] lines = captured.toString(StandardCharsets.UTF_8).trim().split("\\R");
        if (lines.length != 2) {
            throw new AssertionError("Expected 2 output lines but got " + lines.length);
        }
        assertEquals("101 John IT", lines[0]);
        assertEquals("102 David IT", lines[1]);
    }

    private static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected '" + expected + "' but was '" + actual + "'");
        }
    }
}

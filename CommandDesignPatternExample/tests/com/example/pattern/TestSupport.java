package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

final class TestSupport {
    private TestSupport() {
    }

    static void assertEquals(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected [" + expected + "] but was [" + actual + "]");
        }
    }

    static void assertTrue(boolean value) {
        if (!value) {
            throw new AssertionError("Expected true");
        }
    }

    static String captureOutput(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream capture = new PrintStream(output);

        try {
            System.setOut(capture);
            action.run();
        } finally {
            System.setOut(originalOut);
            capture.close();
        }

        return output.toString().replace("\r\n", "\n").trim();
    }
}

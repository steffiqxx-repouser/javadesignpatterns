package com.example.pattern;

public final class TestAssertions {
    private TestAssertions() {
    }

    public static void assertEquals(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(
                    "Expected " + expected + " but got " + actual);
        }
    }

    public static void isSame(Object expected, Object actual) {
        if (expected != actual) {
            throw new AssertionError("Expected the same object instance");
        }
    }

    public static void isNotSame(Object first, Object second) {
        if (first == second) {
            throw new AssertionError("Expected different object instances");
        }
    }

    public static void contains(String actual, String expectedSubstring) {
        if (actual == null || !actual.contains(expectedSubstring)) {
            throw new AssertionError(
                    "Expected output to contain \"" + expectedSubstring
                            + "\" but got \"" + actual + "\"");
        }
    }
}

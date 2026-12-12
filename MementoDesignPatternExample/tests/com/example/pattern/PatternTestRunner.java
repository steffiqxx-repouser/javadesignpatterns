package com.example.pattern;

public final class PatternTestRunner {
    public static void main(String[] args) {
        int failures = 0;

        failures += CartMementoTest.run();
        failures += CartHistoryTest.run();
        failures += ShoppingCartTest.run();
        failures += MainTest.run();

        System.out.println("Tests passed: " + (8 - failures));
        System.out.println("Tests failed: " + failures);
        if (failures > 0) {
            throw new AssertionError(failures + " test(s) failed");
        }
    }
}

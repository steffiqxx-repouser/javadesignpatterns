package com.example.pattern;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class CartMementoTest {
    public static int run() {
        int failures = 0;
        failures += assertPass("CartMemento snapshots constructor input",
                CartMementoTest::snapshotsConstructorInput);
        failures += assertPass("CartMemento returns defensive copies",
                CartMementoTest::returnsDefensiveCopies);
        return failures;
    }

    private static void snapshotsConstructorInput() {
        List<String> original = new ArrayList<>(Arrays.asList("Laptop", "Phone"));
        CartMemento memento = new CartMemento(original);

        original.add("Headphones");

        assertEquals(Arrays.asList("Laptop", "Phone"), memento.getSavedProducts());
    }

    private static void returnsDefensiveCopies() {
        CartMemento memento = new CartMemento(Arrays.asList("Laptop"));
        List<String> copy = memento.getSavedProducts();

        copy.add("Phone");

        assertEquals(Arrays.asList("Laptop"), memento.getSavedProducts());
    }

    private static int assertPass(String name, Runnable test) {
        try {
            test.run();
            System.out.println("PASS: " + name);
            return 0;
        } catch (Throwable error) {
            System.out.println("FAIL: " + name);
            error.printStackTrace(System.out);
            return 1;
        }
    }

    private static void assertEquals(List<String> expected, List<String> actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + " but found " + actual);
        }
    }
}

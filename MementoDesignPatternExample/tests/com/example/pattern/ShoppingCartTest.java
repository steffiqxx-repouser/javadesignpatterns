package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;

public final class ShoppingCartTest {
    public static int run() {
        int failures = 0;
        failures += assertPass("ShoppingCart adds and displays products",
                ShoppingCartTest::addsAndDisplaysProducts);
        failures += assertPass("ShoppingCart save captures a snapshot",
                ShoppingCartTest::saveCapturesSnapshot);
        failures += assertPass("ShoppingCart restore replaces the cart",
                ShoppingCartTest::restoreReplacesCart);
        return failures;
    }

    private static void addsAndDisplaysProducts() {
        ShoppingCart cart = new ShoppingCart();
        String output = captureOutput(() -> {
            cart.addProduct("Laptop");
            cart.displayCart();
        });

        assertTrue(output.contains("Laptop added to cart"));
        assertTrue(output.contains("Current Shopping Cart: [Laptop]"));
    }

    private static void saveCapturesSnapshot() {
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct("Laptop");
        CartMemento saved = cart.saveState();

        cart.addProduct("Phone");

        assertEquals(Arrays.asList("Laptop"), saved.getSavedProducts());
    }

    private static void restoreReplacesCart() {
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct("Laptop");
        CartMemento saved = cart.saveState();

        cart.addProduct("Phone");
        cart.restoreState(saved);
        String output = captureOutput(cart::displayCart);

        assertTrue(output.contains("Current Shopping Cart: [Laptop]"));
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

    private static String captureOutput(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream captured = new PrintStream(bytes)) {
            System.setOut(captured);
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return bytes.toString();
    }

    private static void assertEquals(java.util.List<String> expected,
            java.util.List<String> actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + " but found " + actual);
        }
    }

    private static void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Expected condition to be true");
        }
    }
}

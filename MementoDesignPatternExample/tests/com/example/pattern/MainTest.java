package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public final class MainTest {
    public static int run() {
        int failures = 0;
        failures += assertPass("Main executes the shopping cart workflow",
                MainTest::executesShoppingCartWorkflow);
        return failures;
    }

    private static void executesShoppingCartWorkflow() {
        String output = captureOutput(() -> Main.main(new String[0]));

        assertTrue(output.contains("Laptop added to cart"));
        assertTrue(output.contains("Mobile Phone added to cart"));
        assertTrue(output.contains("Headphones added to cart"));
        assertTrue(output.contains(
                "Current Shopping Cart: [Laptop, Mobile Phone, Headphones]"));
        assertTrue(output.contains("Shopping cart state restored"));
        assertTrue(output.contains("Current Shopping Cart: [Laptop, Mobile Phone]"));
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

    private static void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Expected condition to be true");
        }
    }
}

package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PatternPackageTest {
    private static int passed;
    private static int failed;

    public static void main(String[] args) {
        run("CartMemento snapshots constructor input",
                PatternPackageTest::testCartMementoSnapshotsConstructorInput);
        run("CartMemento returns defensive copies",
                PatternPackageTest::testCartMementoReturnsDefensiveCopies);
        run("CartHistory returns saved states in LIFO order",
                PatternPackageTest::testCartHistoryLifoOrder);
        run("CartHistory undo returns null when empty",
                PatternPackageTest::testCartHistoryEmptyUndo);
        run("ShoppingCart adds and displays products",
                PatternPackageTest::testShoppingCartAddAndDisplay);
        run("ShoppingCart save captures a snapshot",
                PatternPackageTest::testShoppingCartSaveSnapshot);
        run("ShoppingCart restore replaces the cart",
                PatternPackageTest::testShoppingCartRestore);
        run("Main executes the shopping cart workflow",
                PatternPackageTest::testMainWorkflow);

        System.out.println("Tests passed: " + passed);
        System.out.println("Tests failed: " + failed);
        if (failed > 0) {
            throw new AssertionError(failed + " test(s) failed");
        }
    }

    private static void testCartMementoSnapshotsConstructorInput() {
        List<String> original = new ArrayList<>(Arrays.asList("Laptop", "Phone"));
        CartMemento memento = new CartMemento(original);

        original.add("Headphones");

        assertEquals(Arrays.asList("Laptop", "Phone"), memento.getSavedProducts());
    }

    private static void testCartMementoReturnsDefensiveCopies() {
        CartMemento memento = new CartMemento(Arrays.asList("Laptop"));
        List<String> copy = memento.getSavedProducts();

        copy.add("Phone");

        assertEquals(Arrays.asList("Laptop"), memento.getSavedProducts());
    }

    private static void testCartHistoryLifoOrder() {
        CartHistory history = new CartHistory();
        CartMemento first = new CartMemento(Arrays.asList("Laptop"));
        CartMemento second = new CartMemento(Arrays.asList("Laptop", "Phone"));

        history.save(first);
        history.save(second);

        assertSame(second, history.undo());
        assertSame(first, history.undo());
    }

    private static void testCartHistoryEmptyUndo() {
        assertNull(new CartHistory().undo());
    }

    private static void testShoppingCartAddAndDisplay() {
        ShoppingCart cart = new ShoppingCart();
        String output = captureOutput(() -> {
            cart.addProduct("Laptop");
            cart.displayCart();
        });

        assertTrue(output.contains("Laptop added to cart"));
        assertTrue(output.contains("Current Shopping Cart: [Laptop]"));
    }

    private static void testShoppingCartSaveSnapshot() {
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct("Laptop");
        CartMemento saved = cart.saveState();

        cart.addProduct("Phone");

        assertEquals(Arrays.asList("Laptop"), saved.getSavedProducts());
    }

    private static void testShoppingCartRestore() {
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct("Laptop");
        CartMemento saved = cart.saveState();

        cart.addProduct("Phone");
        cart.restoreState(saved);
        String output = captureOutput(cart::displayCart);

        assertTrue(output.contains("Current Shopping Cart: [Laptop]"));
    }

    private static void testMainWorkflow() {
        String output = captureOutput(() -> Main.main(new String[0]));

        assertTrue(output.contains("Laptop added to cart"));
        assertTrue(output.contains("Mobile Phone added to cart"));
        assertTrue(output.contains("Headphones added to cart"));
        assertTrue(output.contains("Current Shopping Cart: [Laptop, Mobile Phone, Headphones]"));
        assertTrue(output.contains("Shopping cart state restored"));
        assertTrue(output.contains("Current Shopping Cart: [Laptop, Mobile Phone]"));
    }

    private static void run(String name, Runnable test) {
        try {
            test.run();
            passed++;
            System.out.println("PASS: " + name);
        } catch (Throwable error) {
            failed++;
            System.out.println("FAIL: " + name);
            error.printStackTrace(System.out);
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

    private static void assertEquals(List<String> expected, List<String> actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + " but found " + actual);
        }
    }

    private static void assertSame(Object expected, Object actual) {
        if (expected != actual) {
            throw new AssertionError("Expected the same object instance");
        }
    }

    private static void assertNull(Object actual) {
        if (actual != null) {
            throw new AssertionError("Expected null but found " + actual);
        }
    }

    private static void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Expected condition to be true");
        }
    }
}

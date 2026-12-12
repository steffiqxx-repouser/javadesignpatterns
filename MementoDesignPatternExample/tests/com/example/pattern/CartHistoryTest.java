package com.example.pattern;

import java.util.Arrays;

public final class CartHistoryTest {
    public static int run() {
        int failures = 0;
        failures += assertPass("CartHistory returns saved states in LIFO order",
                CartHistoryTest::returnsStatesInLifoOrder);
        failures += assertPass("CartHistory undo returns null when empty",
                CartHistoryTest::emptyUndoReturnsNull);
        return failures;
    }

    private static void returnsStatesInLifoOrder() {
        CartHistory history = new CartHistory();
        CartMemento first = new CartMemento(Arrays.asList("Laptop"));
        CartMemento second = new CartMemento(Arrays.asList("Laptop", "Phone"));

        history.save(first);
        history.save(second);

        assertSame(second, history.undo());
        assertSame(first, history.undo());
    }

    private static void emptyUndoReturnsNull() {
        assertNull(new CartHistory().undo());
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
}

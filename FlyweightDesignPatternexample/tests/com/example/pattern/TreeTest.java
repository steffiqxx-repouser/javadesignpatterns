package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class TreeTest {
    public static void run() {
        treeStoresAndReturnsItsFlyweightType();
        treeDrawUsesExtrinsicPositionAndHeight();
    }

    private static void treeStoresAndReturnsItsFlyweightType() {
        TreeType type = new TreeType("Birch", "White", "BirchTexture");
        Tree tree = new Tree(1, 2, 3, type);

        TestAssertions.isSame(type, tree.getType());
    }

    private static void treeDrawUsesExtrinsicPositionAndHeight() {
        TreeType type = new TreeType("Pine", "DarkGreen", "PineTexture");
        Tree tree = new Tree(50, 60, 25, type);
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));
            tree.draw();
        } finally {
            System.setOut(originalOut);
        }

        String message = output.toString();
        TestAssertions.contains(message, "Position: (50, 60)");
        TestAssertions.contains(message, "Height: 25");
    }
}

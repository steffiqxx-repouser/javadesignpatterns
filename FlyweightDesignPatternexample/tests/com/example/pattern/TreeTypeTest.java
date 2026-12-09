package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class TreeTypeTest {
    public static void run() {
        treeTypeDrawIncludesNameColorTexturePositionAndHeight();
    }

    private static void treeTypeDrawIncludesNameColorTexturePositionAndHeight() {
        TreeType type = new TreeType("Oak", "Green", "OakTexture");
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));
            type.draw(10, 20, 15);
        } finally {
            System.setOut(originalOut);
        }

        String message = output.toString();
        TestAssertions.contains(message, "Drawing Oak tree");
        TestAssertions.contains(message, "Color: Green");
        TestAssertions.contains(message, "Texture: OakTexture");
        TestAssertions.contains(message, "Position: (10, 20)");
        TestAssertions.contains(message, "Height: 15");
    }
}

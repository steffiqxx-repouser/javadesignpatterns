package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class FlyweightDemoTest {
    public static void run() {
        demoMainUsesFourTreesAndTwoSharedTypes();
    }

    private static void demoMainUsesFourTreesAndTwoSharedTypes() {
        int initialCount = TreeFactory.getSharedTypeCount();
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));
            FlyweightDemo.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String message = output.toString();
        TestAssertions.contains(message, "Total tree objects: 4");
        TestAssertions.contains(message, "oak1 and oak2 share type: true");
        TestAssertions.assertEquals(initialCount + 2,
                TreeFactory.getSharedTypeCount());
    }
}

package com.example.pattern;

public class MainTest {
    public static void main(String[] args) {
        testMainExecutesOnThenOff();
        System.out.println("MainTest passed");
    }

    private static void testMainExecutesOnThenOff() {
        String output = TestSupport.captureOutput(() -> Main.main(new String[0]));

        TestSupport.assertEquals("Light is ON\nLight is OFF", output);
    }
}

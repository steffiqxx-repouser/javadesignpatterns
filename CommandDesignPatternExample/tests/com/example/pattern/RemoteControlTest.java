package com.example.pattern;

public class RemoteControlTest {
    public static void main(String[] args) {
        testPressButtonExecutesSetCommand();
        testPressButtonDoesNothingWithoutCommand();
        testSetCommandReplacesPreviousCommand();
        System.out.println("RemoteControlTest passed");
    }

    private static void testPressButtonExecutesSetCommand() {
        RemoteControl remote = new RemoteControl();
        int[] executionCount = {0};

        remote.setCommand(() -> executionCount[0]++);
        remote.pressButton();

        TestSupport.assertEquals(1, executionCount[0]);
    }

    private static void testPressButtonDoesNothingWithoutCommand() {
        RemoteControl remote = new RemoteControl();

        String output = TestSupport.captureOutput(remote::pressButton);

        TestSupport.assertEquals("", output);
    }

    private static void testSetCommandReplacesPreviousCommand() {
        RemoteControl remote = new RemoteControl();
        int[] onCount = {0};
        int[] offCount = {0};

        remote.setCommand(() -> onCount[0]++);
        remote.setCommand(() -> offCount[0]++);
        remote.pressButton();

        TestSupport.assertEquals(0, onCount[0]);
        TestSupport.assertEquals(1, offCount[0]);
    }
}

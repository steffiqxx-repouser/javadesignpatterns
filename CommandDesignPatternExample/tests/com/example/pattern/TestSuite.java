package com.example.pattern;

public class TestSuite {
    public static void main(String[] args) {
        CommandTest.main(args);
        LightTest.main(args);
        LightOnCommandTest.main(args);
        LightOffCommandTest.main(args);
        RemoteControlTest.main(args);
        MainTest.main(args);
        System.out.println("All tests passed");
    }
}

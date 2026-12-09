package com.example.pattern;

public class CommandTest {
    public static void main(String[] args) {
        testExecuteCanBeImplementedByLambda();
        System.out.println("CommandTest passed");
    }

    private static void testExecuteCanBeImplementedByLambda() {
        int[] executionCount = {0};
        Command command = () -> executionCount[0]++;

        command.execute();

        TestSupport.assertEquals(1, executionCount[0]);
    }
}

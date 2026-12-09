package com.example.pattern;

public class TestRunner {
    public static void main(String[] args) {
        int passed = 0;

        passed += run("TreeTypeTest", TreeTypeTest::run);
        passed += run("TreeFactoryTest", TreeFactoryTest::run);
        passed += run("TreeTest", TreeTest::run);
        passed += run("FlyweightDemoTest", FlyweightDemoTest::run);

        System.out.println("Passed test classes: " + passed + "/4");
    }

    private static int run(String testClassName, Runnable testClass) {
        try {
            testClass.run();
            System.out.println("PASS " + testClassName);
            return 1;
        } catch (Throwable error) {
            System.out.println("FAIL " + testClassName);
            error.printStackTrace(System.out);
            return 0;
        }
    }
}

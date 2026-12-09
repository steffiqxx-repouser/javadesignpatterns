package com.example.pattern;

public final class PatternTestRunner {
    private static int passed;
    private static int failed;

    private PatternTestRunner() {
    }

    public static void main(String[] args) {
        runTestClass("Television", TelevisionTest::run);
        runTestClass("DVDPlayer", DVDPlayerTest::run);
        runTestClass("SoundSystem", SoundSystemTest::run);
        runTestClass("HomeTheaterFacade", HomeTheaterFacadeTest::run);
        runTestClass("Main", MainTest::run);

        System.out.println();
        System.out.println("Test summary: " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void runTestClass(String className, Runnable tests) {
        try {
            tests.run();
            System.out.println(className + ": passed");
        } catch (AssertionError error) {
            failed++;
            System.out.println(className + ": failed - " + error.getMessage());
        } catch (Throwable error) {
            failed++;
            System.out.println(className + ": failed - " + error);
        }
    }

    public static void assertEquals(String testName, Object expected, Object actual) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(testName + " - expected <" + expected + "> but was <" + actual + ">");
        }
        passed++;
    }
}

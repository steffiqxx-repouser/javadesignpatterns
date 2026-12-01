package com.example.pattern;

public class PatternTestSuite {
	public static void main(String[] args) {
		run("ProductTest", ProductTest::run);
		run("ProductIteratorTest", ProductIteratorTest::run);
		run("ProductCatalogTest", ProductCatalogTest::run);
		run("MainTest", MainTest::run);
		System.out.println("All pattern tests passed.");
	}

	private static void run(String name, Runnable testClass) {
		try {
			testClass.run();
			System.out.println(name + ": PASSED");
		} catch (AssertionError | Exception error) {
			System.out.println(name + ": FAILED");
			throw error;
		}
	}
}

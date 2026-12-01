package com.example.pattern;

public class ProductTest {
	public static void run() {
		gettersReturnConstructorValues();
		toStringReturnsNameAndPrice();
	}

	private static void gettersReturnConstructorValues() {
		Product product = new Product("Laptop", 15577.2757);

		assertEquals("Laptop", product.getProductName());
		assertEquals(15577.2757, product.getPrice());
	}

	private static void toStringReturnsNameAndPrice() {
		Product product = new Product("Headphones", 1999.95);

		assertEquals("Headphones - Rs.1999.95", product.toString());
	}

	private static void assertEquals(String expected, String actual) {
		if (!expected.equals(actual)) {
			throw new AssertionError("Expected [" + expected + "] but got [" + actual + "]");
		}
	}

	private static void assertEquals(double expected, double actual) {
		if (Double.compare(expected, actual) != 0) {
			throw new AssertionError("Expected [" + expected + "] but got [" + actual + "]");
		}
	}
}

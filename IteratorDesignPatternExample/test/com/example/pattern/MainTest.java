package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class MainTest {
	public static void run() {
		mainPrintsAllCatalogProductsInOrder();
	}

	private static void mainPrintsAllCatalogProductsInOrder() {
		PrintStream originalOut = System.out;
		ByteArrayOutputStream output = new ByteArrayOutputStream();

		try {
			System.setOut(new PrintStream(output));
			Main.main(new String[0]);
		} finally {
			System.setOut(originalOut);
		}

		String[] lines = output.toString().split("\\r?\\n");
		assertEquals("E-Commerce Product Catalog:", lines[0]);
		assertEquals("Laptop - Rs.15577.2757", lines[1]);
		assertEquals("Mobile Phone - Rs.3557.75", lines[2]);
		assertEquals("Headphones - Rs.1999.95", lines[3]);
		assertEquals("Smart Watch - Rs.4599.95", lines[4]);
		assertEquals("abc - Rs.2222.99", lines[5]);
		assertEquals("abc - Rs.5555.27", lines[6]);
		assertEquals("abc - Rs.2526.25", lines[7]);
		assertEquals("abc - Rs.2859.25", lines[8]);
		assertEquals("abc - Rs.2221.25", lines[9]);
		assertEquals("abc - Rs.2127.25", lines[10]);
		assertEquals("abc - Rs.4527.55", lines[11]);
	}

	private static void assertEquals(String expected, String actual) {
		if (!expected.equals(actual)) {
			throw new AssertionError("Expected [" + expected + "] but got [" + actual + "]");
		}
	}
}

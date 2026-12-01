package com.example.pattern;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class ProductIteratorTest {
	public static void run() {
		emptyIteratorHasNoElements();
		iteratorReturnsProductsInListOrder();
		hasNextDoesNotAdvancePosition();
		nextThrowsAfterLastElement();
	}

	private static void emptyIteratorHasNoElements() {
		ProductIterator iterator = new ProductIterator(Arrays.asList());

		assertFalse(iterator.hasNext());
	}

	private static void iteratorReturnsProductsInListOrder() {
		Product laptop = new Product("Laptop", 1000);
		Product phone = new Product("Mobile Phone", 500);
		List<Product> products = Arrays.asList(laptop, phone);
		Iterator<Product> iterator = new ProductIterator(products);

		assertTrue(iterator.hasNext());
		assertSame(laptop, iterator.next());
		assertTrue(iterator.hasNext());
		assertSame(phone, iterator.next());
		assertFalse(iterator.hasNext());
	}

	private static void hasNextDoesNotAdvancePosition() {
		Product product = new Product("Headphones", 250);
		ProductIterator iterator = new ProductIterator(Arrays.asList(product));

		assertTrue(iterator.hasNext());
		assertTrue(iterator.hasNext());
		assertSame(product, iterator.next());
	}

	private static void nextThrowsAfterLastElement() {
		ProductIterator iterator = new ProductIterator(Arrays.asList());

		try {
			iterator.next();
			throw new AssertionError("Expected NoSuchElementException");
		} catch (NoSuchElementException expected) {
			// Expected behavior.
		}
	}

	private static void assertTrue(boolean actual) {
		if (!actual) {
			throw new AssertionError("Expected true");
		}
	}

	private static void assertFalse(boolean actual) {
		if (actual) {
			throw new AssertionError("Expected false");
		}
	}

	private static void assertSame(Object expected, Object actual) {
		if (expected != actual) {
			throw new AssertionError("Expected the same object reference");
		}
	}
}

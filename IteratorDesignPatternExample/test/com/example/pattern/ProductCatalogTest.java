package com.example.pattern;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ProductCatalogTest {
	public static void run() {
		emptyCatalogReturnsEmptyIterator();
		addProductMakesItAvailableThroughIterator();
		iteratorPreservesInsertionOrder();
		oneIteratorDoesNotConsumeAnotherIterator();
	}

	private static void emptyCatalogReturnsEmptyIterator() {
		ProductCatalog catalog = new ProductCatalog();
		Iterator<Product> iterator = catalog.createIterator();

		assertFalse(iterator.hasNext());
		try {
			iterator.next();
			throw new AssertionError("Expected NoSuchElementException");
		} catch (NoSuchElementException expected) {
			// Expected behavior.
		}
	}

	private static void addProductMakesItAvailableThroughIterator() {
		ProductCatalog catalog = new ProductCatalog();
		Product product = new Product("Laptop", 15577.2757);
		catalog.addProduct(product);

		Iterator<Product> iterator = catalog.createIterator();

		assertTrue(iterator.hasNext());
		assertSame(product, iterator.next());
		assertFalse(iterator.hasNext());
	}

	private static void iteratorPreservesInsertionOrder() {
		ProductCatalog catalog = new ProductCatalog();
		Product first = new Product("Laptop", 1000);
		Product second = new Product("Mobile Phone", 500);
		catalog.addProduct(first);
		catalog.addProduct(second);

		Iterator<Product> iterator = catalog.createIterator();

		assertSame(first, iterator.next());
		assertSame(second, iterator.next());
	}

	private static void oneIteratorDoesNotConsumeAnotherIterator() {
		ProductCatalog catalog = new ProductCatalog();
		catalog.addProduct(new Product("Laptop", 1000));
		Iterator<Product> firstIterator = catalog.createIterator();
		Iterator<Product> secondIterator = catalog.createIterator();

		firstIterator.next();

		assertTrue(secondIterator.hasNext());
		assertTrue(secondIterator.next() != null);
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

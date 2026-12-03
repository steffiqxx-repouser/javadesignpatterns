package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class EmployeeTest {

    public static void main(String[] args) {
        constructorStoresValues();
        cloneCreatesSeparateEmployee();
        cloningCopiesPrimitiveAndStringFields();
        displayPrintsEmployeeDetails();

        System.out.println("EmployeeTest: all tests passed");
    }

    static void constructorStoresValues() {
        Employee employee = new Employee(101, "John", "IT");

        assertEquals(101, employee.id);
        assertEquals("John", employee.name);
        assertEquals("IT", employee.department);
    }

    static void cloneCreatesSeparateEmployee() {
        Employee original = new Employee(101, "John", "IT");
        Employee copy = original.clone();

        assertNotSame(original, copy);
        copy.id = 102;
        copy.name = "David";

        assertEquals(101, original.id);
        assertEquals("John", original.name);
    }

    static void cloningCopiesPrimitiveAndStringFields() {
        Employee original = new Employee(201, "Alice", "HR");
        Employee copy = original.clone();

        assertEquals(original.id, copy.id);
        assertEquals(original.name, copy.name);
        assertEquals(original.department, copy.department);
    }

    static void displayPrintsEmployeeDetails() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));
            new Employee(301, "Sam", "Finance").display();
        } finally {
            System.setOut(originalOut);
        }

        assertEquals(
                "301 Sam Finance",
                captured.toString(StandardCharsets.UTF_8).trim());
    }

    private static void assertEquals(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError("Expected " + expected + " but was " + actual);
        }
    }

    private static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected '" + expected + "' but was '" + actual + "'");
        }
    }

    private static void assertNotSame(Object first, Object second) {
        if (first == second) {
            throw new AssertionError("Expected two distinct objects");
        }
    }
}

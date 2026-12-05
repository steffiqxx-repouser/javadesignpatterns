package com.example.pattern;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DocumentProxyTest {

    private PrintStream originalOut;
    private ByteArrayOutputStream output;

    @BeforeEach
    void captureOutput() {
        originalOut = System.out;
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
    }

    @Test
    void adminLoadsAndDisplaysDocument() {
        DocumentProxy proxy = new DocumentProxy("EmployeeData.pdf", "ADMIN");

        proxy.display();

        assertTrue(output.toString().contains("Loading document: EmployeeData.pdf"));
        assertTrue(output.toString().contains("Displaying confidential document: EmployeeData.pdf"));
    }

    @Test
    void adminProxyLoadsDocumentOnlyOnce() {
        DocumentProxy proxy = new DocumentProxy("EmployeeData.pdf", "ADMIN");

        proxy.display();
        proxy.display();

        assertEquals(1, countOccurrences(output.toString(), "Loading document:"));
        assertEquals(2, countOccurrences(output.toString(), "Displaying confidential document:"));
    }

    @Test
    void employeeIsDeniedWithoutLoadingDocument() {
        DocumentProxy proxy = new DocumentProxy("EmployeeData.pdf", "EMPLOYEE");

        proxy.display();

        assertEquals("Access Denied! You are not authorized." + System.lineSeparator(),
                output.toString());
        assertFalse(output.toString().contains("Loading document:"));
    }

    @Test
    void roleCheckIsCaseSensitive() {
        DocumentProxy proxy = new DocumentProxy("EmployeeData.pdf", "admin");

        proxy.display();

        assertEquals("Access Denied! You are not authorized." + System.lineSeparator(),
                output.toString());
    }

    @Test
    void nullRoleIsDeniedWithoutLoadingDocument() {
        DocumentProxy proxy = new DocumentProxy("EmployeeData.pdf", null);

        proxy.display();

        assertEquals("Access Denied! You are not authorized." + System.lineSeparator(),
                output.toString());
    }

    private int countOccurrences(String text, String value) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(value, index)) >= 0) {
            count++;
            index += value.length();
        }
        return count;
    }
}

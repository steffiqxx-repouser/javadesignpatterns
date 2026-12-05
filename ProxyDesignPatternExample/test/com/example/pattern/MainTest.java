package com.example.pattern;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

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
    void mainShowsAdminDocumentAndDeniesEmployeeDocument() {
        Main.main(new String[0]);

        String result = output.toString();
        assertTrue(result.contains("Loading document: EmployeeData.pdf"));
        assertTrue(result.contains("Displaying confidential document: EmployeeData.pdf"));
        assertTrue(result.contains("----------------"));
        assertTrue(result.contains("Access Denied! You are not authorized."));
    }

    @Test
    void mainPrintsEmployeeDenialAfterSeparator() {
        Main.main(new String[0]);

        String expectedSuffix = "----------------" + System.lineSeparator()
                + "Access Denied! You are not authorized." + System.lineSeparator();
        assertTrue(output.toString().endsWith(expectedSuffix));
    }

    @Test
    void mainProducesOneLoadingMessageAndOneDisplayMessage() {
        Main.main(new String[0]);

        String result = output.toString();
        assertEquals(1, countOccurrences(result, "Loading document:"));
        assertEquals(1, countOccurrences(result, "Displaying confidential document:"));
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

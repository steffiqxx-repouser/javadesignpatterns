package com.example.pattern;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RealDocumentTest {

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
    void constructorLoadsDocument() {
        new RealDocument("report.pdf");

        assertEquals("Loading document: report.pdf" + System.lineSeparator(),
                output.toString());
    }

    @Test
    void displayPrintsConfidentialDocumentName() {
        RealDocument document = new RealDocument("report.pdf");
        output.reset();

        document.display();

        assertEquals("Displaying confidential document: report.pdf" + System.lineSeparator(),
                output.toString());
    }

    @Test
    void displayCanBeCalledMoreThanOnce() {
        RealDocument document = new RealDocument("empty.pdf");
        output.reset();

        document.display();
        document.display();

        String result = output.toString();
        assertTrue(result.contains("Displaying confidential document: empty.pdf"));
        assertEquals(2, result.split("Displaying confidential document:", -1).length - 1);
    }
}

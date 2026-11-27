package com.example.pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ConcreteExporterTest {

    private PrintStream originalOut;
    private ByteArrayOutputStream output;

    @BeforeEach
    void captureStandardOutput() {
        originalOut = System.out;
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restoreStandardOutput() {
        System.setOut(originalOut);
    }

    @Test
    void pdfExporterWritesPdfOutput() {
        new PdfExporter().export("quarterly report");

        assertEquals("Exporting as PDF: quarterly report" + System.lineSeparator(),
                output.toString(StandardCharsets.UTF_8));
    }

    @Test
    void wordExporterWritesWordOutput() {
        new WordExporter().export("quarterly report");

        assertEquals("Exporting as Word: quarterly report" + System.lineSeparator(),
                output.toString(StandardCharsets.UTF_8));
    }

    @Test
    void htmlExporterWritesHtmlOutput() {
        new HtmlExporter().export("quarterly report");

        assertEquals("Exporting as HTML: quarterly report" + System.lineSeparator(),
                output.toString(StandardCharsets.UTF_8));
    }
}

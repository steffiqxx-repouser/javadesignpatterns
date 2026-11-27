package com.example.pattern;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ExporterFactoryTest {

    @Test
    void createsPdfExporter() {
        assertInstanceOf(PdfExporter.class, ExporterFactory.createExporter("PDF"));
    }

    @Test
    void createsWordExporter() {
        assertInstanceOf(WordExporter.class, ExporterFactory.createExporter("WORD"));
    }

    @Test
    void createsHtmlExporter() {
        assertInstanceOf(HtmlExporter.class, ExporterFactory.createExporter("HTML"));
    }

    @Test
    void formatMatchingIsCaseInsensitive() {
        assertInstanceOf(PdfExporter.class, ExporterFactory.createExporter("pdf"));
        assertInstanceOf(WordExporter.class, ExporterFactory.createExporter("wOrD"));
        assertInstanceOf(HtmlExporter.class, ExporterFactory.createExporter("html"));
    }

    @Test
    void rejectsNullFormat() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> ExporterFactory.createExporter(null));

        assertEquals("Format cannot be null", exception.getMessage());
    }

    @Test
    void rejectsUnsupportedFormat() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> ExporterFactory.createExporter("CSV"));

        assertEquals("Unsupported format: CSV", exception.getMessage());
    }
}

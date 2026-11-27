package com.example.pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DocumentExporterTest {

    @Test
    void implementationsReceiveExportContentThroughTheInterface() {
        String[] received = new String[1];
        DocumentExporter exporter = content -> received[0] = content;

        exporter.export("test content");

        assertEquals("test content", received[0]);
    }
}

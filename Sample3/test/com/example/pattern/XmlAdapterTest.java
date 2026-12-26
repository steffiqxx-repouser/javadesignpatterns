package com.example.pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class XmlAdapterTest {

    @Test
    void legacyProcessorReturnsProcessingMessageForPath() {
        assertEquals("Processing XML from: report.xml",
                new LegacyXmlProcessor().loadXmlFile("report.xml"));
    }

    @Test
    void adapterDelegatesToLegacyProcessor() {
        DocumentReader reader = new XmlDocumentAdapter(new LegacyXmlProcessor());

        assertEquals("Processing XML from: report.xml", reader.readDocument("report.xml"));
    }
}

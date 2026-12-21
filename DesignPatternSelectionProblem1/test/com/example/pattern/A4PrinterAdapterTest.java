package com.example.pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class A4PrinterAdapterTest {
    @Test
    void adaptsA4RequestToA3MediaWithoutResizingTheDocument() {
        Printer printer = new A4PrinterAdapter(new LegacyPrinter());

        PrintResult result = printer.print(new Document("report.pdf"), PaperSize.A4);

        assertEquals(PaperSize.A4, result.requestedSize());
        assertEquals(PaperSize.A3, result.loadedMedia());
        assertEquals(100.0, result.scalePercent());
    }

    @ParameterizedTest
    @EnumSource(value = PaperSize.class, names = {"A3", "A5"})
    void continuesToPrintNativelySupportedSizes(PaperSize paperSize) {
        Printer printer = new A4PrinterAdapter(new LegacyPrinter());

        PrintResult result = printer.print(new Document("report.pdf"), paperSize);

        assertEquals(paperSize, result.requestedSize());
        assertEquals(paperSize, result.loadedMedia());
        assertEquals(100.0, result.scalePercent());
    }

    @Test
    void legacyPrinterStillRejectsA4WithoutAdapter() {
        LegacyPrinter printer = new LegacyPrinter();

        assertThrows(
                IllegalArgumentException.class,
                () -> printer.print(new Document("report.pdf"), PaperSize.A4));
    }
}

package com.example.pattern;

import java.util.Objects;

public final class A4PrinterAdapter implements Printer {
    private final LegacyPrinter legacyPrinter;

    public A4PrinterAdapter(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = Objects.requireNonNull(legacyPrinter, "legacyPrinter");
    }

    @Override
    public PrintResult print(Document document, PaperSize paperSize) {
        Objects.requireNonNull(document, "document");
        Objects.requireNonNull(paperSize, "paperSize");

        if (paperSize != PaperSize.A4) {
            return legacyPrinter.print(document, paperSize);
        }

        return legacyPrinter.printWithSettings(
                document, PaperSize.A4, PaperSize.A3, 100.0);
    }
}

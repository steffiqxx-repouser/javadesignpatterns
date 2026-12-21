package com.example.pattern;

import java.util.Locale;
import java.util.Objects;

public final class LegacyPrinter implements Printer {
    @Override
    public PrintResult print(Document document, PaperSize paperSize) {
        Objects.requireNonNull(document, "document");
        Objects.requireNonNull(paperSize, "paperSize");
        return printWithSettings(document, paperSize, paperSize, 100.0);
    }

    PrintResult printWithSettings(
            Document document,
            PaperSize requestedSize,
            PaperSize loadedMedia,
            double scalePercent) {
        Objects.requireNonNull(document, "document");
        Objects.requireNonNull(requestedSize, "requestedSize");
        Objects.requireNonNull(loadedMedia, "loadedMedia");

        if (loadedMedia != PaperSize.A3 && loadedMedia != PaperSize.A5) {
            throw new IllegalArgumentException(
                    "Legacy printer supports only A3 and A5 media");
        }
        if (!Double.isFinite(scalePercent) || scalePercent <= 0.0 || scalePercent > 100.0) {
            throw new IllegalArgumentException("Scale must be greater than 0 and at most 100");
        }

        PrintResult result = new PrintResult(
                document.name(), requestedSize, loadedMedia, scalePercent);
        System.out.printf(
                Locale.ROOT,
                "Printing '%s': requested %s, loaded %s, scale %.1f%%%n",
                result.documentName(),
                result.requestedSize(),
                result.loadedMedia(),
                result.scalePercent());
        return result;
    }
}

package com.example.pattern;

public class Main {
    public static void main(String[] args) {
        Printer printer = new A4PrinterAdapter(new LegacyPrinter());
        Document report = new Document("annual-report.pdf");

        printer.print(report, PaperSize.A4);
        printer.print(report, PaperSize.A5);
    }
}

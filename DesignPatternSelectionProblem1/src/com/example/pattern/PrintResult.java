package com.example.pattern;

public record PrintResult(
        String documentName,
        PaperSize requestedSize,
        PaperSize loadedMedia,
        double scalePercent) {
}

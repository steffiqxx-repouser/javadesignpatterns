package com.example.pattern;

public record Document(String name) {
    public Document {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Document name must not be blank");
        }
    }
}

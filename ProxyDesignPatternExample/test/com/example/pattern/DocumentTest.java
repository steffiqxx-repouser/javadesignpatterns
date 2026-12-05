package com.example.pattern;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentTest {

    @Test
    void displayImplementationsCanBeInvoked() {
        final int[] displayCount = {0};
        Document document = () -> displayCount[0]++;

        assertDoesNotThrow(document::display);
        assertEquals(1, displayCount[0]);
    }
}

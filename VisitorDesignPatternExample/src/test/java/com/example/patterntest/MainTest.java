package com.example.patterntest;

import com.example.pattern.Main;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    private PrintStream originalOut;
    private ByteArrayOutputStream output;

    @BeforeEach
    void captureOutput() {
        originalOut = System.out;
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
    }

    @Test
    void mainRunsOnlineExamThenWrittenExamEvaluation() {
        Main.main(new String[0]);

        assertEquals(
                "Students registered" + System.lineSeparator()
                        + "Online examination" + System.lineSeparator()
                        + "Automatic evaluation" + System.lineSeparator()
                        + "Results published" + System.lineSeparator()
                        + "Manual evaluation" + System.lineSeparator(),
                output.toString()
        );
    }
}

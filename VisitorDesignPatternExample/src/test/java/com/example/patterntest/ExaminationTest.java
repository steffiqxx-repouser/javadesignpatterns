package com.example.patterntest;

import com.example.pattern.Examination;
import com.example.pattern.OnlineExamination;
import com.example.pattern.WrittenExam;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExaminationTest {

    private final ByteArrayOutputStream output = new ByteArrayOutputStream();
    private PrintStream originalOut;

    @BeforeEach
    void captureOutput() {
        originalOut = System.out;
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
    }

    @Test
    void writtenExamRunsTemplateMethodInExpectedOrder() {
        Examination examination = new WrittenExam();

        examination.conduct();

        assertEquals(
                "Students registered" + System.lineSeparator()
                        + "Written examination" + System.lineSeparator()
                        + "Manual evaluation" + System.lineSeparator()
                        + "Results published" + System.lineSeparator(),
                output.toString()
        );
    }

    @Test
    void onlineExamRunsTemplateMethodInExpectedOrder() {
        Examination examination = new OnlineExamination();

        examination.conduct();

        assertEquals(
                "Students registered" + System.lineSeparator()
                        + "Online examination" + System.lineSeparator()
                        + "Automatic evaluation" + System.lineSeparator()
                        + "Results published" + System.lineSeparator(),
                output.toString()
        );
    }

    @Test
    void writtenExamIsAnExamination() {
        assertInstanceOf(Examination.class, new WrittenExam());
    }

    @Test
    void onlineExamIsAnExamination() {
        assertInstanceOf(Examination.class, new OnlineExamination());
    }

    @Test
    void writtenExamEvaluationCanBeInvokedDirectly() {
        Examination examination = new WrittenExam();

        examination.evaluate();

        assertEquals("Manual evaluation" + System.lineSeparator(), output.toString());
    }

    @Test
    void conductExamCanBeInvokedDirectly() {
        OnlineExamination examination = new OnlineExamination();

        examination.conductExam();

        assertEquals("Online examination" + System.lineSeparator(), output.toString());
    }

    @Test
    void writtenExamClassIsAccessibleFromTestPackage() {
        assertTrue(Modifier.isPublic(WrittenExam.class.getModifiers()));
    }
}

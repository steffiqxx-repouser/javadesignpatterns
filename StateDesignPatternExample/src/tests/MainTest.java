package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

import com.example.pattern.Main;

class MainTest {

    @Test
    void mainPrintsTheLifecycleStatuses() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));
            Main.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        assertEquals(
            "BOOKED" + System.lineSeparator()
                + "Appointment confirmed." + System.lineSeparator()
                + "CONFIRMED" + System.lineSeparator()
                + "Consultation started." + System.lineSeparator()
                + "IN_PROGRESS" + System.lineSeparator()
                + "Consultation completed." + System.lineSeparator()
                + "COMPLETED" + System.lineSeparator(),
            output.toString()
        );
    }
}

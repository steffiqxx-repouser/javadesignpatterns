package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.example.pattern.Appointment;
import com.example.pattern.ConfirmedState;

class ConfirmedStateTest {

    @Test
    void getNameReturnsConfirmed() {
        assertEquals("CONFIRMED", new ConfirmedState().getName());
    }

    @Test
    void confirmKeepsAppointmentConfirmed() {
        Appointment appointment = new Appointment();
        appointment.confirm();

        appointment.confirm();

        assertEquals("CONFIRMED", appointment.getStatus());
    }

    @Test
    void startConsultationMovesAppointmentToInProgress() {
        Appointment appointment = new Appointment();
        appointment.confirm();

        appointment.startConsultation();

        assertEquals("IN_PROGRESS", appointment.getStatus());
    }

    @Test
    void completeIsRejected() {
        Appointment appointment = new Appointment();
        appointment.confirm();

        assertThrows(IllegalStateException.class,
            () -> appointment.complete());
        assertEquals("CONFIRMED", appointment.getStatus());
    }

    @Test
    void cancelMovesAppointmentToCancelled() {
        Appointment appointment = new Appointment();
        appointment.confirm();

        appointment.cancel();

        assertEquals("CANCELLED", appointment.getStatus());
    }
}

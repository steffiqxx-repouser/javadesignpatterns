package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.example.pattern.Appointment;
import com.example.pattern.CompletedState;

class CompletedStateTest {

    @Test
    void getNameReturnsCompleted() {
        assertEquals("COMPLETED", new CompletedState().getName());
    }

    @Test
    void confirmIsRejected() {
        Appointment appointment = createCompletedAppointment();

        assertThrows(IllegalStateException.class,
            () -> appointment.confirm());
        assertEquals("COMPLETED", appointment.getStatus());
    }

    @Test
    void startConsultationIsRejected() {
        Appointment appointment = createCompletedAppointment();

        assertThrows(IllegalStateException.class,
            () -> appointment.startConsultation());
        assertEquals("COMPLETED", appointment.getStatus());
    }

    @Test
    void repeatedCompleteKeepsAppointmentCompleted() {
        Appointment appointment = createCompletedAppointment();

        appointment.complete();

        assertEquals("COMPLETED", appointment.getStatus());
    }

    @Test
    void cancelIsRejected() {
        Appointment appointment = createCompletedAppointment();

        assertThrows(IllegalStateException.class,
            () -> appointment.cancel());
        assertEquals("COMPLETED", appointment.getStatus());
    }

    private Appointment createCompletedAppointment() {
        Appointment appointment = new Appointment();
        appointment.confirm();
        appointment.startConsultation();
        appointment.complete();
        return appointment;
    }
}

package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.example.pattern.Appointment;
import com.example.pattern.CancelledState;

class CancelledStateTest {

    @Test
    void getNameReturnsCancelled() {
        assertEquals("CANCELLED", new CancelledState().getName());
    }

    @Test
    void confirmIsRejected() {
        Appointment appointment = createCancelledAppointment();

        assertThrows(IllegalStateException.class,
            () -> appointment.confirm());
        assertEquals("CANCELLED", appointment.getStatus());
    }

    @Test
    void startConsultationIsRejected() {
        Appointment appointment = createCancelledAppointment();

        assertThrows(IllegalStateException.class,
            () -> appointment.startConsultation());
        assertEquals("CANCELLED", appointment.getStatus());
    }

    @Test
    void completeIsRejected() {
        Appointment appointment = createCancelledAppointment();

        assertThrows(IllegalStateException.class,
            () -> appointment.complete());
        assertEquals("CANCELLED", appointment.getStatus());
    }

    @Test
    void repeatedCancelKeepsAppointmentCancelled() {
        Appointment appointment = createCancelledAppointment();

        appointment.cancel();

        assertEquals("CANCELLED", appointment.getStatus());
    }

    private Appointment createCancelledAppointment() {
        Appointment appointment = new Appointment();
        appointment.cancel();
        return appointment;
    }
}

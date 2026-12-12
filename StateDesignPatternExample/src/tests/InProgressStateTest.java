package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.example.pattern.Appointment;
import com.example.pattern.InProgressState;

class InProgressStateTest {

    @Test
    void getNameReturnsInProgress() {
        assertEquals("IN_PROGRESS", new InProgressState().getName());
    }

    @Test
    void confirmIsRejected() {
        Appointment appointment = createInProgressAppointment();

        assertThrows(IllegalStateException.class,
            () -> appointment.confirm());
        assertEquals("IN_PROGRESS", appointment.getStatus());
    }

    @Test
    void repeatedStartConsultationKeepsAppointmentInProgress() {
        Appointment appointment = createInProgressAppointment();

        appointment.startConsultation();

        assertEquals("IN_PROGRESS", appointment.getStatus());
    }

    @Test
    void completeMovesAppointmentToCompleted() {
        Appointment appointment = createInProgressAppointment();

        appointment.complete();

        assertEquals("COMPLETED", appointment.getStatus());
    }

    @Test
    void cancelIsRejected() {
        Appointment appointment = createInProgressAppointment();

        assertThrows(IllegalStateException.class,
            () -> appointment.cancel());
        assertEquals("IN_PROGRESS", appointment.getStatus());
    }

    private Appointment createInProgressAppointment() {
        Appointment appointment = new Appointment();
        appointment.confirm();
        appointment.startConsultation();
        return appointment;
    }
}

package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.example.pattern.Appointment;
import com.example.pattern.BookedState;

class BookedStateTest {

    @Test
    void getNameReturnsBooked() {
        assertEquals("BOOKED", new BookedState().getName());
    }

    @Test
    void confirmMovesAppointmentToConfirmed() {
        Appointment appointment = new Appointment();

        appointment.confirm();

        assertEquals("CONFIRMED", appointment.getStatus());
    }

    @Test
    void startConsultationIsRejected() {
        Appointment appointment = new Appointment();

        assertThrows(IllegalStateException.class,
            () -> appointment.startConsultation());
        assertEquals("BOOKED", appointment.getStatus());
    }

    @Test
    void completeIsRejected() {
        Appointment appointment = new Appointment();

        assertThrows(IllegalStateException.class,
            () -> appointment.complete());
        assertEquals("BOOKED", appointment.getStatus());
    }

    @Test
    void cancelMovesAppointmentToCancelled() {
        Appointment appointment = new Appointment();

        appointment.cancel();

        assertEquals("CANCELLED", appointment.getStatus());
    }
}

package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.example.pattern.Appointment;
import com.example.pattern.CancelledState;
import com.example.pattern.CompletedState;
import com.example.pattern.ConfirmedState;

class AppointmentTest {

    @Test
    void startsInBookedState() {
        Appointment appointment = new Appointment();

        assertEquals("BOOKED", appointment.getStatus());
    }

    @Test
    void transitionsThroughConsultationLifecycle() {
        Appointment appointment = new Appointment();

        appointment.confirm();
        assertEquals("CONFIRMED", appointment.getStatus());

        appointment.startConsultation();
        assertEquals("IN_PROGRESS", appointment.getStatus());

        appointment.complete();
        assertEquals("COMPLETED", appointment.getStatus());
    }

    @Test
    void setStateAllowsAnExistingStateToBeAssigned() {
        Appointment appointment = new Appointment();

        appointment.setState(new ConfirmedState());
        assertEquals("CONFIRMED", appointment.getStatus());

        appointment.setState(new CancelledState());
        assertEquals("CANCELLED", appointment.getStatus());

        appointment.setState(new CompletedState());
        assertEquals("COMPLETED", appointment.getStatus());
    }
}

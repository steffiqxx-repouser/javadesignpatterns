package tests;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import org.junit.jupiter.api.Test;

import com.example.pattern.AppointmentState;
import com.example.pattern.BookedState;
import com.example.pattern.CancelledState;
import com.example.pattern.CompletedState;
import com.example.pattern.ConfirmedState;
import com.example.pattern.InProgressState;

class AppointmentStateTest {

    @Test
    void allStateImplementationsImplementAppointmentState() {
        assertInstanceOf(AppointmentState.class, new BookedState());
        assertInstanceOf(AppointmentState.class, new ConfirmedState());
        assertInstanceOf(AppointmentState.class, new InProgressState());
        assertInstanceOf(AppointmentState.class, new CompletedState());
        assertInstanceOf(AppointmentState.class, new CancelledState());
    }
}

package com.example.pattern;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

class StrategyPatternTest {

    private String captureOutput(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));
            action.run();
        } finally {
            System.setOut(original);
        }

        return output.toString();
    }

    @Test
    void debitCardPaymentUsesLastFourCardDigits() {
        String output = captureOutput(() -> new DebitCardPayment("1234567812345678").pay(2500.00));

        assertTrue(output.contains("2500.0"));
        assertTrue(output.contains("5678"));
    }

    @Test
    void neftPaymentPrintsAccountIdentifier() {
        String output = captureOutput(() -> new NeftPayment("customer@example.com").pay(1500.00));

        assertTrue(output.contains("1500.0"));
        assertTrue(output.contains("customer@example.com"));
    }

    @Test
    void rtgsPaymentPrintsAccountIdentifier() {
        String output = captureOutput(() -> new RtgsPayment("account@example.com").pay(3000.00));

        assertTrue(output.contains("3000.0"));
        assertTrue(output.contains("account@example.com"));
    }

    @Test
    void upiPaymentPrintsUpiId() {
        String output = captureOutput(() -> new UpiPayment("customer@upi").pay(500.00));

        assertTrue(output.contains("500.0"));
        assertTrue(output.contains("customer@upi"));
    }

    @Test
    void paymentServiceCanChangeStrategy() {
        PaymentService service = new PaymentService(new UpiPayment("first@upi"));
        String firstOutput = captureOutput(() -> service.checkout(100));

        service.setPaymentStrategy(new NeftPayment("second@example.com"));
        String secondOutput = captureOutput(() -> service.checkout(200));

        assertTrue(firstOutput.contains("first@upi"));
        assertTrue(secondOutput.contains("second@example.com"));
    }

    @Test
    void paymentStrategyInterfaceCanBeImplemented() {
        final boolean[] invoked = { false };
        PaymentStrategy strategy = amount -> invoked[0] = amount == 42.0;

        strategy.pay(42.0);

        assertTrue(invoked[0]);
    }

    @Test
    void mainRunsStrategyDemo() {
        String output = captureOutput(() -> Main.main(new String[0]));

        assertTrue(output.contains("5678"));
        assertTrue(output.contains("customer@example.com"));
        assertTrue(output.contains("customer@upi"));
    }
}

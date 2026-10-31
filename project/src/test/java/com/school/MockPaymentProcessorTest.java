
package com.school;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class MockPaymentProcessorTest {

    @Test
    void shouldProcessValidPayment() throws InvalidPaymentException {
        PaymentProcessor processor = new MockPaymentProcessor();

        boolean result = processor.processPayment(
                new BigDecimal("5000")
        );

        assertTrue(result);
    }

    @Test
    void shouldRejectZeroPayment() {
        PaymentProcessor processor = new MockPaymentProcessor();

        assertThrows(InvalidPaymentException.class, () ->
                processor.processPayment(BigDecimal.ZERO)
        );
    }

    @Test
    void shouldRejectNegativePayment() {
        PaymentProcessor processor = new MockPaymentProcessor();

        assertThrows(InvalidPaymentException.class, () ->
                processor.processPayment(new BigDecimal("-500"))
        );
    }

    @Test
    void shouldRejectNullPayment() {
        PaymentProcessor processor = new MockPaymentProcessor();

        assertThrows(InvalidPaymentException.class, () ->
                processor.processPayment(null)
        );
    }
}


package com.school;

import java.math.BigDecimal;

public class MockPaymentProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment(BigDecimal amount)
            throws InvalidPaymentException {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPaymentException(
                    "Payment amount must be greater than zero"
            );
        }

        return true;
    }
}

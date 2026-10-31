
package com.school;

import java.math.BigDecimal;

public interface PaymentProcessor {

    boolean processPayment(BigDecimal amount)
            throws InvalidPaymentException;
}

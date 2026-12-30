package com.day38.payment;

import java.math.BigDecimal;

public interface PaymentStrategy {
    PaymentReceipt pay(BigDecimal amount);
}

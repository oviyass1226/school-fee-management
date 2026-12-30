package com.day38.payment;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component("UPI")
public class UpiPaymentStrategy implements PaymentStrategy {
    @Override
    public PaymentReceipt pay(BigDecimal amount) {
        return PaymentReceipt.builder()
                .receiptId("UPI-" + UUID.randomUUID().toString().substring(0, 8))
                .provider("UPI")
                .amount(amount)
                .status("SUCCESS")
                .build();
    }
}

package com.day38.payment;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component("CARD")
public class CardPaymentStrategy implements PaymentStrategy {
    @Override
    public PaymentReceipt pay(BigDecimal amount) {
        return PaymentReceipt.builder()
                .receiptId("CARD-" + UUID.randomUUID().toString().substring(0, 8))
                .provider("CARD")
                .amount(amount)
                .status("SUCCESS")
                .build();
    }
}

package com.day38.payment;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PaymentProcessorService {

    private final PaymentGatewayFactory factory;

    public PaymentProcessorService(PaymentGatewayFactory factory) {
        this.factory = factory;
    }

    public PaymentReceipt process(String mode, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Payment amount must be positive");
        }
        return factory.getStrategy(mode).pay(amount);
    }
}

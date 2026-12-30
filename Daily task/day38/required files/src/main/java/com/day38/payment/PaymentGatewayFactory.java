package com.day38.payment;

import org.springframework.stereotype.Component;

import java.util.Map;

// Factory pattern backed by Spring's Map<String, PaymentStrategy> bean injection
@Component
public class PaymentGatewayFactory {

    private final Map<String, PaymentStrategy> strategies;

    public PaymentGatewayFactory(Map<String, PaymentStrategy> strategies) {
        this.strategies = strategies;
    }

    public PaymentStrategy getStrategy(String mode) {
        if (mode == null) {
            throw new IllegalArgumentException("Payment mode is required");
        }
        PaymentStrategy strategy = strategies.get(mode.trim().toUpperCase());
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment mode: " + mode);
        }
        return strategy;
    }
}

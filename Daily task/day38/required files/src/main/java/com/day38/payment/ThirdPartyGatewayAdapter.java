package com.day38.payment;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

// Adapter pattern: adapts LegacyThirdPartySdk to PaymentStrategy
@Component("GATEWAY")
public class ThirdPartyGatewayAdapter implements PaymentStrategy {

    private final LegacyThirdPartySdk sdk;

    public ThirdPartyGatewayAdapter(LegacyThirdPartySdk sdk) {
        this.sdk = sdk;
    }

    @Override
    public PaymentReceipt pay(BigDecimal amount) {
        String txRef = sdk.executeCharge(amount.multiply(new BigDecimal("100")).doubleValue());
        return PaymentReceipt.builder()
                .receiptId(txRef)
                .provider("GATEWAY")
                .amount(amount)
                .status("SUCCESS")
                .build();
    }
}

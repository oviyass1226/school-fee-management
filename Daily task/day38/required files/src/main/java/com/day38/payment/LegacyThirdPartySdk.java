package com.day38.payment;

import org.springframework.stereotype.Component;

// Fake third-party gateway SDK with an incompatible method signature
@Component
public class LegacyThirdPartySdk {
    public String executeCharge(double cents) {
        return "EXT-" + Math.round(cents);
    }
}

package com.kata;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

public class DiscountCalculator {

    private static final Map<String, BigDecimal> COUPON_RATES = Map.of(
            "SAVE10", new BigDecimal("0.10"),
            "SAVE20", new BigDecimal("0.20")
    );
    private static final BigDecimal MAX_DISCOUNT_RATE = new BigDecimal("0.30");

    public BigDecimal calculateDiscount(BigDecimal subtotal, CustomerTier tier, String couponCode) {
        BigDecimal tierRate = BigDecimal.valueOf(tier.discountRate());
        BigDecimal couponRate = couponCode == null
                ? BigDecimal.ZERO
                : COUPON_RATES.getOrDefault(couponCode.trim().toUpperCase(), BigDecimal.ZERO);

        BigDecimal effectiveRate = tierRate.add(couponRate).min(MAX_DISCOUNT_RATE);
        return subtotal.multiply(effectiveRate).setScale(2, RoundingMode.HALF_UP);
    }
}

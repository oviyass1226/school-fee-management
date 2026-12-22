package com.school;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FeeCalculator {

    private static final BigDecimal DAILY_LATE_FEE = new BigDecimal("25.00");
    private static final BigDecimal HUNDRED = new BigDecimal("100");

    public BigDecimal calculateTotalFee(BigDecimal baseFee, int discountPercent, int daysLate) {
        if (baseFee == null || baseFee.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Base fee must be non-null and >= 0");
        }
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 100");
        }
        if (daysLate < 0) {
            throw new IllegalArgumentException("Days late must be >= 0");
        }

        BigDecimal discountMultiplier = HUNDRED.subtract(BigDecimal.valueOf(discountPercent))
                .divide(HUNDRED, 4, RoundingMode.HALF_UP);
        BigDecimal discountedFee = baseFee.multiply(discountMultiplier);
        BigDecimal lateFee = DAILY_LATE_FEE.multiply(BigDecimal.valueOf(daysLate));

        return discountedFee.add(lateFee).setScale(2, RoundingMode.HALF_UP);
    }
}

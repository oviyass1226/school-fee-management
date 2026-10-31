
package com.school;

import java.math.BigDecimal;

public class PercentageConcession implements ConcessionStrategy {

    private BigDecimal percentage;

    public PercentageConcession(BigDecimal percentage) {
        if (percentage == null
                || percentage.compareTo(BigDecimal.ZERO) < 0
                || percentage.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException(
                    "Percentage must be between 0 and 100"
            );
        }

        this.percentage = percentage;
    }

    @Override
    public BigDecimal applyConcession(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Amount cannot be null or negative"
            );
        }

        BigDecimal discount = amount.multiply(percentage)
                .divide(new BigDecimal("100"));

        return amount.subtract(discount);
    }
}

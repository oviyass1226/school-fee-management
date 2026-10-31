
package com.school;

import java.math.BigDecimal;

public class FixedConcession implements ConcessionStrategy {

    private BigDecimal concessionAmount;

    public FixedConcession(BigDecimal concessionAmount) {
        if (concessionAmount == null
                || concessionAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Concession amount cannot be null or negative"
            );
        }

        this.concessionAmount = concessionAmount;
    }

    @Override
    public BigDecimal applyConcession(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Amount cannot be null or negative"
            );
        }

        if (concessionAmount.compareTo(amount) > 0) {
            throw new IllegalArgumentException(
                    "Concession cannot exceed the fee amount"
            );
        }

        return amount.subtract(concessionAmount);
    }
}

package com.kata;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class LoyaltyPointsCalculator {

    public int calculatePoints(BigDecimal discountedSubtotal, CustomerTier tier) {
        BigDecimal basePoints = discountedSubtotal.divide(BigDecimal.TEN, 0, RoundingMode.FLOOR);
        return (int) Math.floor(basePoints.doubleValue() * tier.pointsMultiplier());
    }
}

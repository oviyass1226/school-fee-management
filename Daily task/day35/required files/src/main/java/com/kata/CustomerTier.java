package com.kata;

public enum CustomerTier {
    STANDARD(0.00, 1.0),
    SILVER(0.05, 1.25),
    GOLD(0.10, 1.5),
    PLATINUM(0.15, 2.0);

    private final double discountRate;
    private final double pointsMultiplier;

    CustomerTier(double discountRate, double pointsMultiplier) {
        this.discountRate = discountRate;
        this.pointsMultiplier = pointsMultiplier;
    }

    public double discountRate() {
        return discountRate;
    }

    public double pointsMultiplier() {
        return pointsMultiplier;
    }
}

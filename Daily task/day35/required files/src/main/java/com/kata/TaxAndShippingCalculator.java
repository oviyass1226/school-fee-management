package com.kata;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

public class TaxAndShippingCalculator {

    private static final Map<String, BigDecimal> CATEGORY_TAX_RATES = Map.of(
            "BOOKS", new BigDecimal("0.05"),
            "ELECTRONICS", new BigDecimal("0.18")
    );
    private static final BigDecimal DEFAULT_TAX_RATE = new BigDecimal("0.12");
    private static final BigDecimal FREE_SHIPPING_THRESHOLD = new BigDecimal("100.00");
    private static final BigDecimal STANDARD_SHIPPING = new BigDecimal("10.00");
    private static final BigDecimal EXPRESS_SHIPPING = new BigDecimal("25.00");

    public BigDecimal calculateTax(List<OrderItem> items, BigDecimal subtotal, BigDecimal discount) {
        if (subtotal.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        BigDecimal discountedRatio = subtotal.subtract(discount).divide(subtotal, 6, RoundingMode.HALF_UP);
        BigDecimal totalTax = BigDecimal.ZERO;

        for (OrderItem item : items) {
            BigDecimal rate = CATEGORY_TAX_RATES.getOrDefault(
                    item.category() == null ? "" : item.category().trim().toUpperCase(),
                    DEFAULT_TAX_RATE
            );
            BigDecimal taxableLine = item.lineTotal().multiply(discountedRatio);
            totalTax = totalTax.add(taxableLine.multiply(rate));
        }
        return totalTax.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateShipping(BigDecimal discountedSubtotal, CustomerTier tier, boolean express) {
        if (express) {
            return EXPRESS_SHIPPING;
        }
        if (tier == CustomerTier.PLATINUM || discountedSubtotal.compareTo(FREE_SHIPPING_THRESHOLD) >= 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        return STANDARD_SHIPPING;
    }
}

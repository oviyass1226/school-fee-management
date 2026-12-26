package com.kata;

import java.math.BigDecimal;

public record OrderSummary(
        BigDecimal subtotal,
        BigDecimal discount,
        BigDecimal tax,
        BigDecimal shipping,
        BigDecimal total,
        int loyaltyPoints
) {
}

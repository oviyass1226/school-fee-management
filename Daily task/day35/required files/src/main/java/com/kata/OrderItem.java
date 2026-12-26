package com.kata;

import java.math.BigDecimal;

public record OrderItem(String sku, String category, BigDecimal unitPrice, int quantity) {
    public BigDecimal lineTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}

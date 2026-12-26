package com.kata;

import java.util.List;

public record OrderRequest(
        String customerId,
        CustomerTier tier,
        String couponCode,
        boolean expressShipping,
        List<OrderItem> items
) {
}

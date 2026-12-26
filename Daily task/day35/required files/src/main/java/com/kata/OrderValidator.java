package com.kata;

import java.math.BigDecimal;

public class OrderValidator {

    public void validate(OrderRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Order request cannot be null");
        }
        if (request.customerId() == null || request.customerId().isBlank()) {
            throw new IllegalArgumentException("Customer ID is required");
        }
        if (request.tier() == null) {
            throw new IllegalArgumentException("Customer tier is required");
        }
        if (request.items() == null || request.items().isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }
        for (OrderItem item : request.items()) {
            if (item == null || item.unitPrice() == null || item.unitPrice().compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Item unit price must be non-negative");
            }
            if (item.quantity() <= 0) {
                throw new IllegalArgumentException("Item quantity must be positive");
            }
        }
    }
}

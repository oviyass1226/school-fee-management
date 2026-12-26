package com.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderProcessorTest {

    private OrderProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new OrderProcessor();
    }

    @Test
    void process_standardOrderWithBooksAndShipping() {
        OrderRequest request = new OrderRequest(
                "CUST-1",
                CustomerTier.STANDARD,
                null,
                false,
                List.of(new OrderItem("BK-1", "BOOKS", new BigDecimal("40.00"), 2))
        );

        OrderSummary summary = processor.process(request);

        assertEquals(new BigDecimal("80.00"), summary.subtotal());
        assertEquals(new BigDecimal("0.00"), summary.discount());
        assertEquals(new BigDecimal("4.00"), summary.tax());
        assertEquals(new BigDecimal("10.00"), summary.shipping());
        assertEquals(new BigDecimal("94.00"), summary.total());
        assertEquals(8, summary.loyaltyPoints());
    }

    @Test
    void process_goldTierWithCouponAndFreeShipping() {
        OrderRequest request = new OrderRequest(
                "CUST-2",
                CustomerTier.GOLD,
                "SAVE10",
                false,
                List.of(new OrderItem("EL-1", "ELECTRONICS", new BigDecimal("200.00"), 1))
        );

        OrderSummary summary = processor.process(request);

        assertEquals(new BigDecimal("200.00"), summary.subtotal());
        assertEquals(new BigDecimal("40.00"), summary.discount());
        assertEquals(new BigDecimal("28.80"), summary.tax());
        assertEquals(new BigDecimal("0.00"), summary.shipping());
        assertEquals(new BigDecimal("188.80"), summary.total());
        assertEquals(24, summary.loyaltyPoints());
    }

    @Test
    void process_platinumTierCapsDiscountAt30PercentAndUsesExpressShipping() {
        OrderRequest request = new OrderRequest(
                "CUST-3",
                CustomerTier.PLATINUM,
                "SAVE20",
                true,
                List.of(new OrderItem("GEN-1", "OTHER", new BigDecimal("100.00"), 1))
        );

        OrderSummary summary = processor.process(request);

        assertEquals(new BigDecimal("100.00"), summary.subtotal());
        assertEquals(new BigDecimal("30.00"), summary.discount());
        assertEquals(new BigDecimal("8.40"), summary.tax());
        assertEquals(new BigDecimal("25.00"), summary.shipping());
        assertEquals(new BigDecimal("103.40"), summary.total());
        assertEquals(14, summary.loyaltyPoints());
    }

    @Test
    void process_invalidRequestsThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> processor.process(null));
        assertThrows(IllegalArgumentException.class, () -> processor.process(
                new OrderRequest("", CustomerTier.STANDARD, null, false, List.of())));
        assertThrows(IllegalArgumentException.class, () -> processor.process(
                new OrderRequest("CUST-1", CustomerTier.STANDARD, null, false,
                        List.of(new OrderItem("X", "BOOKS", new BigDecimal("-1.00"), 1)))));
    }
}

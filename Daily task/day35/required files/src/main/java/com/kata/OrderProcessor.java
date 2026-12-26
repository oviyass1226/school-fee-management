package com.kata;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class OrderProcessor {

    private final OrderValidator validator;
    private final DiscountCalculator discountCalculator;
    private final TaxAndShippingCalculator taxAndShippingCalculator;
    private final LoyaltyPointsCalculator loyaltyPointsCalculator;

    public OrderProcessor() {
        this(new OrderValidator(), new DiscountCalculator(),
                new TaxAndShippingCalculator(), new LoyaltyPointsCalculator());
    }

    public OrderProcessor(OrderValidator validator,
                          DiscountCalculator discountCalculator,
                          TaxAndShippingCalculator taxAndShippingCalculator,
                          LoyaltyPointsCalculator loyaltyPointsCalculator) {
        this.validator = validator;
        this.discountCalculator = discountCalculator;
        this.taxAndShippingCalculator = taxAndShippingCalculator;
        this.loyaltyPointsCalculator = loyaltyPointsCalculator;
    }

    public OrderSummary process(OrderRequest request) {
        validator.validate(request);

        BigDecimal subtotal = request.items().stream()
                .map(OrderItem::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal discount = discountCalculator.calculateDiscount(subtotal, request.tier(), request.couponCode());
        BigDecimal discountedSubtotal = subtotal.subtract(discount);
        BigDecimal tax = taxAndShippingCalculator.calculateTax(request.items(), subtotal, discount);
        BigDecimal shipping = taxAndShippingCalculator.calculateShipping(
                discountedSubtotal, request.tier(), request.expressShipping());
        BigDecimal total = discountedSubtotal.add(tax).add(shipping).setScale(2, RoundingMode.HALF_UP);
        int points = loyaltyPointsCalculator.calculatePoints(discountedSubtotal, request.tier());

        return new OrderSummary(subtotal, discount, tax, shipping, total, points);
    }
}

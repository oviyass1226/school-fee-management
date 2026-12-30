package com.day38.solid;

import java.math.BigDecimal;

// OCP: Open for extension via DiscountPolicy, closed for modification
public class OcpDiscount {

    public interface DiscountPolicy {
        BigDecimal apply(BigDecimal amount);
    }

    public static class RegularDiscount implements DiscountPolicy {
        @Override
        public BigDecimal apply(BigDecimal amount) {
            return amount.multiply(new BigDecimal("0.95"));
        }
    }

    public static class FestiveDiscount implements DiscountPolicy {
        @Override
        public BigDecimal apply(BigDecimal amount) {
            return amount.multiply(new BigDecimal("0.80"));
        }
    }
}

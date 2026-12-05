package com.hcl.assignment4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FeeDiscountCalculatorTest {

    private final FeeDiscountCalculator calculator = new FeeDiscountCalculator();

    @Test
    void calculatesPercentageDiscountCorrectly() {
        assertEquals(8500.00, calculator.calculateNetPayable(10000.00, 15.0), 0.001);
        assertEquals(10000.00, calculator.calculateNetPayable(10000.00, 0.0), 0.001);
    }

    @Test
    void rejectsInvalidDiscountPercent() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateNetPayable(5000.00, 120.0));
    }

    @Test
    void calculatesInstallmentAndThrowsOnNonNumericInput() {
        assertEquals(4000, calculator.calculateInstallment("12000", 3));
        assertThrows(NumberFormatException.class,
                () -> calculator.calculateInstallment("12,000", 3));
    }
}

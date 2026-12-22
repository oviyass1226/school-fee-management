package com.school;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FeeCalculatorTest {

    private FeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new FeeCalculator();
    }

    @ParameterizedTest(name = "base={0}, discount={1}%, daysLate={2} -> expected={3}")
    @DisplayName("Calculate total fee across normal and boundary cases")
    @CsvSource({
            "1000.00, 0,   0, 1000.00",
            "1000.00, 10,  0,  900.00",
            "1000.00, 25,  2,  800.00",
            "1500.50, 15,  1, 1300.43",
            "   0.00, 0,   0,    0.00",
            "   0.00, 50,  3,   75.00",
            "1000.00, 100, 0,    0.00",
            "1000.00, 100, 4,  100.00",
            " 500.00, 0,   5,  625.00",
            "2000.00, 50,  0, 1000.00"
    })
    void calculateTotalFee_normalAndBoundaryCases(String base, int discountPercent, int daysLate, String expected) {
        BigDecimal result = calculator.calculateTotalFee(new BigDecimal(base.trim()), discountPercent, daysLate);
        assertEquals(new BigDecimal(expected.trim()), result);
    }

    @Test
    @DisplayName("Throws when base fee is null or negative")
    void calculateTotalFee_invalidBaseFee_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateTotalFee(null, 0, 0));
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateTotalFee(new BigDecimal("-0.01"), 0, 0));
    }

    @Test
    @DisplayName("Throws when discount percent is out of [0, 100]")
    void calculateTotalFee_invalidDiscount_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateTotalFee(new BigDecimal("1000.00"), -1, 0));
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateTotalFee(new BigDecimal("1000.00"), 101, 0));
    }

    @Test
    @DisplayName("Throws when days late is negative")
    void calculateTotalFee_negativeDaysLate_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateTotalFee(new BigDecimal("1000.00"), 10, -1));
    }
}

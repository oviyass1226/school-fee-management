
package com.school;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ConcessionStrategyTest {

    @Test
    void shouldApplyPercentageConcession() {
        ConcessionStrategy strategy =
                new PercentageConcession(new BigDecimal("10"));

        BigDecimal result =
                strategy.applyConcession(new BigDecimal("20000"));

        assertEquals(0, result.compareTo(new BigDecimal("18000")));
    }

    @Test
    void shouldApplyFixedConcession() {
        ConcessionStrategy strategy =
                new FixedConcession(new BigDecimal("2000"));

        BigDecimal result =
                strategy.applyConcession(new BigDecimal("20000"));

        assertEquals(0, result.compareTo(new BigDecimal("18000")));
    }

    @Test
    void shouldRejectPercentageAbove100() {
        assertThrows(IllegalArgumentException.class, () ->
                new PercentageConcession(new BigDecimal("110"))
        );
    }

    @Test
    void shouldRejectFixedConcessionGreaterThanFee() {
        ConcessionStrategy strategy =
                new FixedConcession(new BigDecimal("25000"));

        assertThrows(IllegalArgumentException.class, () ->
                strategy.applyConcession(new BigDecimal("20000"))
        );
    }
}

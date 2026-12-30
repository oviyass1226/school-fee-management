package com.day38.solid;

import java.math.BigDecimal;

// SRP: Separate calculation from formatting/printing
public class SrpInvoice {

    public static class InvoiceCalculator {
        public BigDecimal calculateTotal(BigDecimal amount, BigDecimal taxRate) {
            return amount.add(amount.multiply(taxRate));
        }
    }

    public static class InvoiceFormatter {
        public String format(BigDecimal total) {
            return "INVOICE TOTAL: " + total;
        }
    }
}

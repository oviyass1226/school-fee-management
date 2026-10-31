
package com.school;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Receipt {

    private final String receiptId;
    private final String invoiceId;
    private final BigDecimal amount;
    private final LocalDateTime paymentDate;

    private Receipt(Builder builder) {
        this.receiptId = builder.receiptId;
        this.invoiceId = builder.invoiceId;
        this.amount = builder.amount;
        this.paymentDate = builder.paymentDate;
    }

    public String getReceiptId() {
        return receiptId;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public static class Builder {

        private String receiptId;
        private String invoiceId;
        private BigDecimal amount;
        private LocalDateTime paymentDate;

        public Builder receiptId(String receiptId) {
            this.receiptId = receiptId;
            return this;
        }

        public Builder invoiceId(String invoiceId) {
            this.invoiceId = invoiceId;
            return this;
        }

        public Builder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public Builder paymentDate(LocalDateTime paymentDate) {
            this.paymentDate = paymentDate;
            return this;
        }

        public Receipt build() {
            if (receiptId == null || receiptId.trim().isEmpty()
                    || invoiceId == null || invoiceId.trim().isEmpty()
                    || amount == null || amount.compareTo(BigDecimal.ZERO) <= 0
                    || paymentDate == null) {
                throw new IllegalArgumentException(
                        "All receipt details must be valid"
                );
            }

            return new Receipt(this);
        }
    }
}

package com.day38.payment;

import java.math.BigDecimal;
import java.time.Instant;

// Builder pattern for immutable payment receipts
public final class PaymentReceipt {

    private final String receiptId;
    private final String provider;
    private final BigDecimal amount;
    private final String status;
    private final Instant timestamp;

    private PaymentReceipt(Builder builder) {
        this.receiptId = builder.receiptId;
        this.provider = builder.provider;
        this.amount = builder.amount;
        this.status = builder.status;
        this.timestamp = builder.timestamp;
    }

    public String getReceiptId() {
        return receiptId;
    }

    public String getProvider() {
        return provider;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String receiptId;
        private String provider;
        private BigDecimal amount;
        private String status = "SUCCESS";
        private Instant timestamp = Instant.now();

        public Builder receiptId(String receiptId) {
            this.receiptId = receiptId;
            return this;
        }

        public Builder provider(String provider) {
            this.provider = provider;
            return this;
        }

        public Builder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public Builder timestamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public PaymentReceipt build() {
            return new PaymentReceipt(this);
        }
    }
}

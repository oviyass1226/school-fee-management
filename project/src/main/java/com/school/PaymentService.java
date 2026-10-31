
package com.school;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PaymentService {

    private PaymentProcessor paymentProcessor;
    private List<Receipt> receipts = new ArrayList<>();

    public PaymentService(PaymentProcessor paymentProcessor) {
        if (paymentProcessor == null) {
            throw new IllegalArgumentException(
                    "Payment processor cannot be null"
            );
        }

        this.paymentProcessor = paymentProcessor;
    }

    public boolean makePayment(Invoice invoice, BigDecimal amount)
            throws InvalidPaymentException {

        if (invoice == null) {
            throw new IllegalArgumentException(
                    "Invoice cannot be null"
            );
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPaymentException(
                    "Payment amount must be greater than zero"
            );
        }

        if (amount.compareTo(invoice.getBalance()) > 0) {
            throw new InvalidPaymentException(
                    "Payment cannot exceed the outstanding balance"
            );
        }

        boolean success = paymentProcessor.processPayment(amount);

        if (success) {
            invoice.recordPayment(amount);

            Receipt receipt = new Receipt.Builder()
                    .receiptId("REC" + (receipts.size() + 1))
                    .invoiceId(invoice.getInvoiceId())
                    .amount(amount)
                    .paymentDate(LocalDateTime.now())
                    .build();

            receipts.add(receipt);
        }

        return success;
    }

    public List<Receipt> getReceipts() {
        return new ArrayList<>(receipts);
    }
}


package com.school.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ReceiptResponse {

    private Integer receiptId;
    private String receiptNumber;
    private Integer paymentId;
    private BigDecimal amount;
    private String paymentMethod;
    private LocalDateTime paymentDate;
    private String invoiceNumber;
    private LocalDateTime issuedAt;
    private String receiptStatus;

    public ReceiptResponse(
            Integer receiptId,
            String receiptNumber,
            Integer paymentId,
            BigDecimal amount,
            String paymentMethod,
            LocalDateTime paymentDate,
            String invoiceNumber,
            LocalDateTime issuedAt,
            String receiptStatus) {

        this.receiptId = receiptId;
        this.receiptNumber = receiptNumber;
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.invoiceNumber = invoiceNumber;
        this.issuedAt = issuedAt;
        this.receiptStatus = receiptStatus;
    }

    public Integer getReceiptId() { return receiptId; }
    public String getReceiptNumber() { return receiptNumber; }
    public Integer getPaymentId() { return paymentId; }
    public BigDecimal getAmount() { return amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public LocalDateTime getPaymentDate() { return paymentDate; }
    public String getInvoiceNumber() { return invoiceNumber; }
    public LocalDateTime getIssuedAt() { return issuedAt; }
    public String getReceiptStatus() { return receiptStatus; }
}

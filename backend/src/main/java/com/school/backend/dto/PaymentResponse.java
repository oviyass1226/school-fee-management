
package com.school.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentResponse {

    private Integer paymentId;
    private Integer invoiceId;
    private String invoiceNumber;
    private Integer studentId;
    private String studentName;
    private Integer collectedBy;
    private LocalDateTime paymentDate;
    private BigDecimal amount;
    private String paymentMethod;
    private String transactionReference;
    private String paymentStatus;

    public PaymentResponse(
            Integer paymentId,
            Integer invoiceId,
            String invoiceNumber,
            Integer studentId,
            String studentName,
            Integer collectedBy,
            LocalDateTime paymentDate,
            BigDecimal amount,
            String paymentMethod,
            String transactionReference,
            String paymentStatus) {

        this.paymentId = paymentId;
        this.invoiceId = invoiceId;
        this.invoiceNumber = invoiceNumber;
        this.studentId = studentId;
        this.studentName = studentName;
        this.collectedBy = collectedBy;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.transactionReference = transactionReference;
        this.paymentStatus = paymentStatus;
    }

    public Integer getPaymentId() { return paymentId; }
    public Integer getInvoiceId() { return invoiceId; }
    public String getInvoiceNumber() { return invoiceNumber; }
    public Integer getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public Integer getCollectedBy() { return collectedBy; }
    public LocalDateTime getPaymentDate() { return paymentDate; }
    public BigDecimal getAmount() { return amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getTransactionReference() { return transactionReference; }
    public String getPaymentStatus() { return paymentStatus; }
}

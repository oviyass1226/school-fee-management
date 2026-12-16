
package com.school.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class InvoiceResponse {

    private Integer invoiceId;
    private String invoiceNumber;
    private Integer studentId;
    private String studentName;
    private String academicYear;
    private String term;
    private LocalDate invoiceDate;
    private LocalDate dueDate;
    private BigDecimal totalAmount;
    private BigDecimal concessionAmount;
    private BigDecimal finalAmount;
    private BigDecimal paidAmount;
    private String status;
    private List<InvoiceItemResponse> invoiceItems;

    public InvoiceResponse(
            Integer invoiceId,
            String invoiceNumber,
            Integer studentId,
            String studentName,
            String academicYear,
            String term,
            LocalDate invoiceDate,
            LocalDate dueDate,
            BigDecimal totalAmount,
            BigDecimal concessionAmount,
            BigDecimal finalAmount,
            BigDecimal paidAmount,
            String status,
            List<InvoiceItemResponse> invoiceItems) {

        this.invoiceId = invoiceId;
        this.invoiceNumber = invoiceNumber;
        this.studentId = studentId;
        this.studentName = studentName;
        this.academicYear = academicYear;
        this.term = term;
        this.invoiceDate = invoiceDate;
        this.dueDate = dueDate;
        this.totalAmount = totalAmount;
        this.concessionAmount = concessionAmount;
        this.finalAmount = finalAmount;
        this.paidAmount = paidAmount;
        this.status = status;
        this.invoiceItems = invoiceItems;
    }

    public Integer getInvoiceId() { return invoiceId; }
    public String getInvoiceNumber() { return invoiceNumber; }
    public Integer getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getAcademicYear() { return academicYear; }
    public String getTerm() { return term; }
    public LocalDate getInvoiceDate() { return invoiceDate; }
    public LocalDate getDueDate() { return dueDate; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public BigDecimal getConcessionAmount() { return concessionAmount; }
    public BigDecimal getFinalAmount() { return finalAmount; }
    public BigDecimal getPaidAmount() { return paidAmount; }
    public String getStatus() { return status; }
    public List<InvoiceItemResponse> getInvoiceItems() { return invoiceItems; }
}

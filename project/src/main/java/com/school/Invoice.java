
package com.school;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Invoice {

    private String invoiceId;
    private Student student;
    private String term;
    private InvoiceStatus status;
    private BigDecimal amountPaid;
    private BigDecimal finalAmount;
    private List<FeeHead> feeHeads;

    public Invoice(String invoiceId, Student student, String term) {

        if (invoiceId == null || invoiceId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Invoice ID cannot be empty"
            );
        }

        if (student == null) {
            throw new IllegalArgumentException(
                    "Student cannot be null"
            );
        }

        if (term == null || term.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Term cannot be empty"
            );
        }

        this.invoiceId = invoiceId.trim();
        this.student = student;
        this.term = term.trim();
        this.status = InvoiceStatus.UNPAID;
        this.amountPaid = BigDecimal.ZERO;
        this.finalAmount = null;
        this.feeHeads = new ArrayList<>();
    }

    public void addFeeHead(FeeHead feeHead) {

        if (feeHead == null) {
            throw new IllegalArgumentException(
                    "Fee head cannot be null"
            );
        }

        feeHeads.add(feeHead);
    }

    public BigDecimal calculateTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (FeeHead feeHead : feeHeads) {
            total = total.add(feeHead.getAmount());
        }

        return total;
    }
    public void applyConcession(ConcessionStrategy strategy) {

    if (strategy == null) {
        throw new IllegalArgumentException(
                "Concession strategy cannot be null"
        );
    }

    if (amountPaid.compareTo(BigDecimal.ZERO) > 0) {
        throw new IllegalStateException(
                "Cannot apply concession after payment"
        );
    }

    finalAmount = strategy.applyConcession(calculateTotal());
}

    public String getInvoiceId() {
        return invoiceId;
    }

    public Student getStudent() {
        return student;
    }

    public String getTerm() {
        return term;
    }

    public InvoiceStatus getStatus() {
        return status;
    }

    public List<FeeHead> getFeeHeads() {
        return new ArrayList<>(feeHeads);
    }
    
    public void displayInvoice() {
        System.out.println("Invoice ID: " + invoiceId);
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getName());
        System.out.println("Class: " + student.getClassName());
        System.out.println("Term: " + term);

        System.out.println("Fee Details:");

        for (FeeHead feeHead : feeHeads) {
            System.out.println(
                    feeHead.getName() + ": Rs. " + feeHead.getAmount()
            );
        }

        System.out.println("Original Total: Rs. " + calculateTotal());
        System.out.println("Final Invoice Amount: Rs. " + getFinalAmount());
        System.out.println("Status: " + status);
    }

    
public BigDecimal getBalance() {

    BigDecimal total = (finalAmount != null)
            ? finalAmount
            : calculateTotal();

    return total.subtract(amountPaid);
}
public BigDecimal getFinalAmount() {

    return (finalAmount != null)
            ? finalAmount
            : calculateTotal();
}
public BigDecimal getAmountPaid() {
    return amountPaid;
}
public void recordPayment(BigDecimal amount) {

    if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException(
                "Payment amount must be greater than zero"
        );
    }

    if (amount.compareTo(getBalance()) > 0) {
        throw new IllegalArgumentException(
                "Payment cannot exceed the outstanding balance"
        );
    }

    amountPaid = amountPaid.add(amount);

    if (amountPaid.compareTo(getFinalAmount()) == 0) {
        status = InvoiceStatus.PAID;
    } else {
        status = InvoiceStatus.PARTIALLY_PAID;
    }
}

}

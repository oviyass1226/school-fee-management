
package com.school;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) throws InvalidPaymentException {

        // 1. Create a student
        Student student = new Student("S001", "Anu", "10-A");

        System.out.println("===== STUDENT DETAILS =====");
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Name: " + student.getName());
        System.out.println("Class: " + student.getClassName());

        // 2. Create an invoice
        Invoice invoice = new Invoice("INV101", student, "Term 1");

        invoice.addFeeHead(
                new FeeHead("Tuition", new BigDecimal("20000"))
        );

        invoice.addFeeHead(
                new FeeHead("Transport", new BigDecimal("5000"))
        );

        System.out.println("\n===== ORIGINAL INVOICE =====");
        invoice.displayInvoice();

        // 3. Apply concession to invoice
ConcessionStrategy concession =
        new PercentageConcession(new BigDecimal("10"));
invoice.applyConcession(concession);
System.out.println("\n===== UPDATED INVOICE =====");
invoice.displayInvoice();

System.out.println("\n===== CONCESSION =====");
System.out.println("Original Fee: Rs. " + invoice.calculateTotal());
System.out.println("Discounted Fee: Rs. " + invoice.getFinalAmount());

        // 4. Process a payment
        PaymentService paymentService =
                new PaymentService(new MockPaymentProcessor());

        paymentService.makePayment(
                invoice, new BigDecimal("5000")
        );

        System.out.println("\n===== PAYMENT DETAILS =====");
        System.out.println("Amount Paid: Rs." + invoice.getAmountPaid());
        System.out.println("Balance: Rs." + invoice.getBalance());
        System.out.println("Status: " + invoice.getStatus());

        // 5. Display receipt
        System.out.println("\n===== RECEIPT =====");

        for (Receipt receipt : paymentService.getReceipts()) {
            System.out.println("Receipt ID: " + receipt.getReceiptId());
            System.out.println("Invoice ID: " + receipt.getInvoiceId());
            System.out.println("Amount: Rs." + receipt.getAmount());
            System.out.println("Date: " + receipt.getPaymentDate());
        }

        // 6. Track unpaid invoices
        DefaulterQueue defaulterQueue = new DefaulterQueue();
        defaulterQueue.addInvoice(invoice);

        System.out.println("\n===== DEFAULTER TRACKING =====");
        System.out.println(
                "Unpaid invoices in queue: "
                        + defaulterQueue.getDefaulterCount()
        );

        Invoice nextDefaulter = defaulterQueue.getNextDefaulter();

        if (nextDefaulter != null) {
            System.out.println(
                    "Outstanding invoice: "
                            + nextDefaulter.getInvoiceId()
            );
            System.out.println(
                    "Outstanding balance: Rs."
                            + nextDefaulter.getBalance()
            );
        }
    }
}

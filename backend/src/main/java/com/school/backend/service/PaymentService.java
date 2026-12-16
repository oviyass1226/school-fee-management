package com.school.backend.service;

import com.school.backend.entity.Invoice;
import com.school.backend.entity.Payment;
import com.school.backend.entity.Receipt;
import com.school.backend.exception.BusinessException;
import com.school.backend.exception.DuplicateResourceException;
import com.school.backend.exception.ResourceNotFoundException;
import com.school.backend.repository.InvoiceRepository;
import com.school.backend.repository.PaymentRepository;
import com.school.backend.repository.ReceiptRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Service
public class PaymentService {

    private static final Set<String> ALLOWED_METHODS = Set.of("CASH", "UPI", "CARD", "BANK_TRANSFER");

    private final PaymentRepository paymentRepository;
    private final InvoiceRepository invoiceRepository;
    private final ReceiptRepository receiptRepository;

    public PaymentService(
            PaymentRepository paymentRepository,
            InvoiceRepository invoiceRepository,
            ReceiptRepository receiptRepository) {
        this.paymentRepository = paymentRepository;
        this.invoiceRepository = invoiceRepository;
        this.receiptRepository = receiptRepository;
    }

    @Transactional
    public Payment recordPayment(Payment payment) {
        Invoice invoice = invoiceRepository.findById(payment.getInvoiceId())
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found with ID: " + payment.getInvoiceId()));

        payment.setInvoice(invoice);

        if (!"SUCCESS".equalsIgnoreCase(payment.getPaymentStatus())) {
            throw new BusinessException("Only successful payments can be recorded.");
        }

        String method = payment.getPaymentMethod() == null ? "" : payment.getPaymentMethod().trim().toUpperCase();
        if (!ALLOWED_METHODS.contains(method)) {
            throw new BusinessException("Unsupported payment method: " + payment.getPaymentMethod());
        }
        payment.setPaymentMethod(method);

        if (payment.getTransactionReference() != null && !payment.getTransactionReference().isBlank()) {
            String ref = payment.getTransactionReference().trim();
            if (paymentRepository.existsByTransactionReference(ref)) {
                throw new DuplicateResourceException("Duplicate transaction reference: " + ref);
            }
            payment.setTransactionReference(ref);
        }

        if (payment.getAmount() == null || payment.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Payment amount must be greater than zero.");
        }

        BigDecimal alreadyPaid = invoice.getPaidAmount() == null ? BigDecimal.ZERO : invoice.getPaidAmount();
        BigDecimal balance = invoice.getFinalAmount().subtract(alreadyPaid);

        if (payment.getAmount().compareTo(balance) > 0) {
            throw new BusinessException("Payment exceeds invoice balance of " + balance);
        }

        if (payment.getPaymentDate() == null) {
            payment.setPaymentDate(LocalDateTime.now());
        }

        Payment savedPayment = paymentRepository.save(payment);

        BigDecimal updatedPaidAmount = alreadyPaid.add(payment.getAmount());
        invoice.setPaidAmount(updatedPaidAmount);
        invoice.setStatus(updatedPaidAmount.compareTo(invoice.getFinalAmount()) == 0 ? "PAID" : "PARTIALLY_PAID");
        invoiceRepository.save(invoice);

        Receipt receipt = new Receipt();
        receipt.setReceiptNumber("REC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        receipt.setPaymentId(savedPayment.getPaymentId());
        receipt.setIssuedAt(LocalDateTime.now());
        receipt.setReceiptStatus("ISSUED");
        receiptRepository.save(receipt);

        return savedPayment;
    }
}

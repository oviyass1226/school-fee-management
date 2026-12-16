
package com.school.backend.controller;

import com.school.backend.dto.PaymentRequest;
import com.school.backend.dto.PaymentResponse;
import com.school.backend.dto.ReceiptResponse;
import com.school.backend.entity.Payment;
import com.school.backend.entity.Receipt;
import com.school.backend.repository.PaymentRepository;
import com.school.backend.repository.ReceiptRepository;
import com.school.backend.service.PaymentService;
import com.school.backend.exception.ResourceNotFoundException;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    private final PaymentService paymentService;
    private final PaymentRepository paymentRepository;
    private final ReceiptRepository receiptRepository;

    public PaymentController(
            PaymentService paymentService,
            PaymentRepository paymentRepository,
            ReceiptRepository receiptRepository) {

        this.paymentService = paymentService;
        this.paymentRepository = paymentRepository;
        this.receiptRepository = receiptRepository;
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','FEE_COLLECTION_STAFF')")
    @GetMapping
    public List<PaymentResponse> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(this::convertToPaymentResponse)
                .toList();
    }

    @PreAuthorize("@parentAccess.canAccessPayment(authentication, #id)")
    @GetMapping("/{id}")
    public PaymentResponse getPaymentById(@PathVariable Integer id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found"));

        return convertToPaymentResponse(payment);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','FEE_COLLECTION_STAFF')")
    @PostMapping
    public org.springframework.http.ResponseEntity<PaymentResponse> recordPayment(
            @Valid @RequestBody PaymentRequest request) {

        Payment payment = new Payment();

        payment.setInvoiceId(request.getInvoiceId());
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setTransactionReference(request.getTransactionReference());

        // Set payment status internally.
        payment.setPaymentStatus("SUCCESS");

        Payment savedPayment = paymentService.recordPayment(payment);

        Payment fetchedPayment = paymentRepository.findById(
                savedPayment.getPaymentId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Payment not found"));

        return org.springframework.http.ResponseEntity
                .status(org.springframework.http.HttpStatus.CREATED)
                .body(convertToPaymentResponse(fetchedPayment));
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','FEE_COLLECTION_STAFF')")
    @GetMapping("/receipts")
    public List<ReceiptResponse> getAllReceipts() {
        return receiptRepository.findAll()
                .stream()
                .map(this::convertToReceiptResponse)
                .toList();
    }

    @PreAuthorize("@parentAccess.canAccessReceiptById(authentication, #id)")
    @GetMapping("/receipts/{id}")
    public ReceiptResponse getReceiptById(@PathVariable Integer id) {
        Receipt receipt = receiptRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Receipt not found"));

        return convertToReceiptResponse(receipt);
    }

    @PreAuthorize("@parentAccess.canAccessReceiptByNumber(authentication, #receiptNumber)")
    @GetMapping("/receipts/number/{receiptNumber}")
    public ReceiptResponse getReceiptByNumber(@PathVariable String receiptNumber) {
        Receipt receipt = receiptRepository.findByReceiptNumber(receiptNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Receipt not found: " + receiptNumber));

        return convertToReceiptResponse(receipt);
    }

    @PreAuthorize("@parentAccess.canAccessPayment(authentication, #paymentId)")
    @GetMapping("/receipts/payment/{paymentId}")
    public ReceiptResponse getReceiptByPaymentId(@PathVariable Integer paymentId) {
        Receipt receipt = receiptRepository.findByPaymentId(paymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Receipt not found for payment ID: " + paymentId));

        return convertToReceiptResponse(receipt);
    }

    private PaymentResponse convertToPaymentResponse(Payment payment) {
        return new PaymentResponse(
                payment.getPaymentId(),
                payment.getInvoiceId(),
                payment.getInvoice().getInvoiceNumber(),
                payment.getInvoice().getStudent().getStudentId(),
                payment.getInvoice().getStudent().getStudentName(),
                payment.getCollectedBy(),
                payment.getPaymentDate(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getTransactionReference(),
                payment.getPaymentStatus()
        );
    }

    private ReceiptResponse convertToReceiptResponse(Receipt receipt) {
        Payment payment = receipt.getPayment();

        return new ReceiptResponse(
                receipt.getReceiptId(),
                receipt.getReceiptNumber(),
                payment.getPaymentId(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getPaymentDate(),
                payment.getInvoice().getInvoiceNumber(),
                receipt.getIssuedAt(),
                receipt.getReceiptStatus()
        );
    }
}

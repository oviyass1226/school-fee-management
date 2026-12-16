package com.school.backend.service;

import com.school.backend.entity.Invoice;
import com.school.backend.entity.Payment;
import com.school.backend.entity.Receipt;
import com.school.backend.exception.BusinessException;
import com.school.backend.exception.DuplicateResourceException;
import com.school.backend.repository.InvoiceRepository;
import com.school.backend.repository.PaymentRepository;
import com.school.backend.repository.ReceiptRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock private PaymentRepository paymentRepository;
    @Mock private InvoiceRepository invoiceRepository;
    @Mock private ReceiptRepository receiptRepository;

    @InjectMocks
    private PaymentService paymentService;

    @Test
    void recordPaymentUpdatesInvoiceAndGeneratesReceipt() {
        Invoice inv = new Invoice();
        inv.setInvoiceId(1);
        inv.setFinalAmount(new BigDecimal("10000.00"));
        inv.setPaidAmount(BigDecimal.ZERO);
        inv.setStatus("UNPAID");

        Payment p = new Payment();
        p.setInvoiceId(1);
        p.setAmount(new BigDecimal("10000.00"));
        p.setPaymentMethod("UPI");
        p.setTransactionReference("UPI-TXN-001");
        p.setPaymentStatus("SUCCESS");

        when(invoiceRepository.findById(1)).thenReturn(Optional.of(inv));
        when(paymentRepository.existsByTransactionReference("UPI-TXN-001")).thenReturn(false);
        when(paymentRepository.save(any())).thenAnswer(a -> {
            Payment saved = a.getArgument(0);
            saved.setPaymentId(77);
            return saved;
        });

        Payment saved = paymentService.recordPayment(p);
        assertEquals(77, saved.getPaymentId());
        assertEquals("PAID", inv.getStatus());
        verify(receiptRepository).save(any(Receipt.class));
    }

    @Test
    void recordPaymentRejectsOverpayment() {
        Invoice inv = new Invoice();
        inv.setInvoiceId(1);
        inv.setFinalAmount(new BigDecimal("5000.00"));
        inv.setPaidAmount(new BigDecimal("4000.00"));

        Payment p = new Payment();
        p.setInvoiceId(1);
        p.setAmount(new BigDecimal("2000.00"));
        p.setPaymentMethod("CASH");
        p.setPaymentStatus("SUCCESS");

        when(invoiceRepository.findById(1)).thenReturn(Optional.of(inv));
        assertThrows(BusinessException.class, () -> paymentService.recordPayment(p));
        verify(receiptRepository, never()).save(any());
    }

    @Test
    void recordPaymentRejectsDuplicateTransactionReference() {
        Invoice inv = new Invoice();
        inv.setInvoiceId(1);
        inv.setFinalAmount(new BigDecimal("5000.00"));

        Payment p = new Payment();
        p.setInvoiceId(1);
        p.setAmount(new BigDecimal("1000.00"));
        p.setPaymentMethod("CARD");
        p.setTransactionReference("DUP-REF");
        p.setPaymentStatus("SUCCESS");

        when(invoiceRepository.findById(1)).thenReturn(Optional.of(inv));
        when(paymentRepository.existsByTransactionReference("DUP-REF")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> paymentService.recordPayment(p));
    }
}

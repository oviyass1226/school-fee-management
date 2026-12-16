package com.school.backend.service;

import com.school.backend.entity.Concession;
import com.school.backend.entity.Invoice;
import com.school.backend.exception.BusinessException;
import com.school.backend.repository.ConcessionRepository;
import com.school.backend.repository.InvoiceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ConcessionServiceTest {

    @Mock private ConcessionRepository concessionRepository;
    @Mock private InvoiceRepository invoiceRepository;

    @InjectMocks
    private ConcessionService concessionService;

    @Test
    void approvePercentageConcessionRecalculatesInvoice() {
        Concession c = new Concession();
        c.setConcessionId(1);
        c.setStudentId(1);
        c.setConcessionType("PERCENTAGE");
        c.setConcessionValue(new BigDecimal("10"));
        c.setApprovalStatus("PENDING");

        Invoice inv = new Invoice();
        inv.setTotalAmount(new BigDecimal("10000.00"));
        inv.setFinalAmount(new BigDecimal("10000.00"));
        inv.setPaidAmount(BigDecimal.ZERO);
        inv.setStatus("UNPAID");

        when(concessionRepository.findById(1)).thenReturn(Optional.of(c));
        when(invoiceRepository.findByStudentId(1)).thenReturn(List.of(inv));
        when(concessionRepository.save(any())).thenAnswer(a -> a.getArgument(0));

        Concession approved = concessionService.approveConcession(1, 2);
        assertEquals("APPROVED", approved.getApprovalStatus());
        assertEquals(new BigDecimal("1000.00"), inv.getConcessionAmount());
        assertEquals(new BigDecimal("9000.00"), inv.getFinalAmount());
    }

    @Test
    void approveFixedConcessionBelowPaidAmountThrowsBusinessException() {
        Concession c = new Concession();
        c.setConcessionId(2);
        c.setStudentId(1);
        c.setConcessionType("FIXED");
        c.setConcessionValue(new BigDecimal("6000.00"));
        c.setApprovalStatus("PENDING");

        Invoice inv = new Invoice();
        inv.setTotalAmount(new BigDecimal("10000.00"));
        inv.setPaidAmount(new BigDecimal("5000.00"));
        inv.setStatus("PARTIALLY_PAID");

        when(concessionRepository.findById(2)).thenReturn(Optional.of(c));
        when(invoiceRepository.findByStudentId(1)).thenReturn(List.of(inv));

        assertThrows(BusinessException.class, () -> concessionService.approveConcession(2, 2));
    }

    @Test
    void rejectPendingConcessionSetsRejectedStatus() {
        Concession c = new Concession();
        c.setConcessionId(3);
        c.setApprovalStatus("PENDING");

        when(concessionRepository.findById(3)).thenReturn(Optional.of(c));
        when(concessionRepository.save(any())).thenAnswer(a -> a.getArgument(0));

        Concession rejected = concessionService.rejectConcession(3);
        assertEquals("REJECTED", rejected.getApprovalStatus());
    }
}

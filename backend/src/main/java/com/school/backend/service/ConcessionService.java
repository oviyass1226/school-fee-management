package com.school.backend.service;

import com.school.backend.entity.Concession;
import com.school.backend.entity.Invoice;
import com.school.backend.exception.BusinessException;
import com.school.backend.exception.ResourceNotFoundException;
import com.school.backend.repository.ConcessionRepository;
import com.school.backend.repository.InvoiceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class ConcessionService {

    private final ConcessionRepository concessionRepository;
    private final InvoiceRepository invoiceRepository;

    public ConcessionService(
            ConcessionRepository concessionRepository,
            InvoiceRepository invoiceRepository) {
        this.concessionRepository = concessionRepository;
        this.invoiceRepository = invoiceRepository;
    }

    @Transactional
    public Concession approveConcession(Integer id, Integer approvedBy) {
        Concession concession = concessionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Concession not found with ID: " + id));

        if (!"PENDING".equalsIgnoreCase(concession.getApprovalStatus())) {
            throw new BusinessException("Only pending concessions can be approved.");
        }

        String type = concession.getConcessionType() == null ? "" : concession.getConcessionType().trim().toUpperCase();
        BigDecimal value = concession.getConcessionValue();
        if (value == null || value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Concession value must be greater than zero.");
        }
        if ("PERCENTAGE".equals(type) && value.compareTo(new BigDecimal("100")) > 0) {
            throw new BusinessException("Concession percentage must be between 0 and 100.");
        }
        if (!"PERCENTAGE".equals(type) && !"FIXED".equals(type)) {
            throw new BusinessException("Unsupported concession type: " + concession.getConcessionType());
        }

        List<Invoice> invoices = invoiceRepository.findByStudentId(concession.getStudentId());
        boolean invoiceUpdated = false;

        for (Invoice invoice : invoices) {
            if (!"UNPAID".equalsIgnoreCase(invoice.getStatus())
                    && !"PARTIALLY_PAID".equalsIgnoreCase(invoice.getStatus())) {
                continue;
            }

            BigDecimal concessionAmount = "PERCENTAGE".equals(type)
                    ? invoice.getTotalAmount().multiply(value).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP)
                    : value.setScale(2, RoundingMode.HALF_UP);

            if (concessionAmount.compareTo(invoice.getTotalAmount()) > 0) {
                throw new BusinessException("Fixed concession cannot exceed total invoice amount.");
            }

            BigDecimal finalAmount = invoice.getTotalAmount().subtract(concessionAmount);
            BigDecimal paidAmount = invoice.getPaidAmount() == null ? BigDecimal.ZERO : invoice.getPaidAmount();

            if (finalAmount.compareTo(paidAmount) < 0) {
                throw new BusinessException("Concession cannot reduce invoice below the amount already paid.");
            }

            invoice.setConcessionAmount(concessionAmount);
            invoice.setFinalAmount(finalAmount);
            if (finalAmount.compareTo(paidAmount) == 0) {
                invoice.setStatus("PAID");
            }
            invoiceRepository.save(invoice);
            invoiceUpdated = true;
        }

        if (!invoiceUpdated) {
            throw new BusinessException("No unpaid or partially paid invoices found for student.");
        }

        concession.setApprovedBy(approvedBy);
        concession.setApprovalStatus("APPROVED");
        return concessionRepository.save(concession);
    }

    @Transactional
    public Concession rejectConcession(Integer id) {
        Concession concession = concessionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Concession not found with ID: " + id));

        if (!"PENDING".equalsIgnoreCase(concession.getApprovalStatus())) {
            throw new BusinessException("Only pending concessions can be rejected.");
        }

        concession.setApprovalStatus("REJECTED");
        return concessionRepository.save(concession);
    }
}

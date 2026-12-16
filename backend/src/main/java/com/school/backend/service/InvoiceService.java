package com.school.backend.service;

import com.school.backend.entity.FeeStructure;
import com.school.backend.entity.Invoice;
import com.school.backend.entity.InvoiceItem;
import com.school.backend.entity.Student;
import com.school.backend.exception.BusinessException;
import com.school.backend.exception.DuplicateResourceException;
import com.school.backend.exception.ResourceNotFoundException;
import com.school.backend.repository.FeeStructureRepository;
import com.school.backend.repository.InvoiceItemRepository;
import com.school.backend.repository.InvoiceRepository;
import com.school.backend.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class InvoiceService {

    private final StudentRepository studentRepository;
    private final FeeStructureRepository feeStructureRepository;
    private final InvoiceRepository invoiceRepository;
    private final InvoiceItemRepository invoiceItemRepository;

    public InvoiceService(
            StudentRepository studentRepository,
            FeeStructureRepository feeStructureRepository,
            InvoiceRepository invoiceRepository,
            InvoiceItemRepository invoiceItemRepository) {
        this.studentRepository = studentRepository;
        this.feeStructureRepository = feeStructureRepository;
        this.invoiceRepository = invoiceRepository;
        this.invoiceItemRepository = invoiceItemRepository;
    }

    @Transactional
    public Invoice generateInvoice(
            Integer studentId,
            String academicYear,
            String term,
            Integer createdBy) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        if (invoiceRepository.existsByStudentIdAndAcademicYearAndTerm(studentId, academicYear, term)) {
            throw new DuplicateResourceException(
                    "Invoice already exists for studentId=" + studentId + ", year=" + academicYear + ", term=" + term);
        }

        List<FeeStructure> feeStructures =
                feeStructureRepository.findByClassIdAndAcademicYearAndTerm(student.getClassId(), academicYear, term);

        if (feeStructures.isEmpty()) {
            throw new BusinessException("No fee structures found for classId=" + student.getClassId()
                    + ", year=" + academicYear + ", term=" + term);
        }

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<InvoiceItem> items = new ArrayList<>();

        for (FeeStructure fee : feeStructures) {
            if (fee.getAmount() == null || fee.getAmount().compareTo(BigDecimal.ZERO) < 0) {
                throw new BusinessException("Invalid fee structure amount for categoryId=" + fee.getFeeCategoryId());
            }
            totalAmount = totalAmount.add(fee.getAmount());

            InvoiceItem item = new InvoiceItem();
            item.setFeeCategoryId(fee.getFeeCategoryId());
            item.setAmount(fee.getAmount());
            items.add(item);
        }

        Invoice invoice = new Invoice();
        invoice.setInvoiceNumber("INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        invoice.setStudentId(studentId);
        invoice.setAcademicYear(academicYear);
        invoice.setTerm(term);
        invoice.setInvoiceDate(LocalDate.now());
        invoice.setDueDate(LocalDate.now().plusDays(30));
        invoice.setTotalAmount(totalAmount);
        invoice.setConcessionAmount(BigDecimal.ZERO);
        invoice.setFinalAmount(totalAmount);
        invoice.setPaidAmount(BigDecimal.ZERO);
        invoice.setStatus("UNPAID");
        invoice.setCreatedBy(createdBy);

        Invoice savedInvoice = invoiceRepository.save(invoice);

        for (InvoiceItem item : items) {
            item.setInvoiceId(savedInvoice.getInvoiceId());
        }
        invoiceItemRepository.saveAll(items);

        return savedInvoice;
    }
}

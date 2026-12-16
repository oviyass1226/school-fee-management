package com.school.backend.service;

import com.school.backend.entity.FeeStructure;
import com.school.backend.entity.Invoice;
import com.school.backend.entity.Student;
import com.school.backend.exception.DuplicateResourceException;
import com.school.backend.exception.ResourceNotFoundException;
import com.school.backend.repository.FeeStructureRepository;
import com.school.backend.repository.InvoiceItemRepository;
import com.school.backend.repository.InvoiceRepository;
import com.school.backend.repository.StudentRepository;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InvoiceServiceTest {

    @Mock private StudentRepository studentRepository;
    @Mock private FeeStructureRepository feeStructureRepository;
    @Mock private InvoiceRepository invoiceRepository;
    @Mock private InvoiceItemRepository invoiceItemRepository;

    @InjectMocks
    private InvoiceService invoiceService;

    @Test
    void generateInvoiceCalculatesTotalAndSavesItems() {
        Student student = new Student();
        student.setStudentId(1);
        student.setClassId(2);

        FeeStructure fs1 = new FeeStructure();
        fs1.setFeeCategoryId(1);
        fs1.setAmount(new BigDecimal("10000.00"));
        FeeStructure fs2 = new FeeStructure();
        fs2.setFeeCategoryId(2);
        fs2.setAmount(new BigDecimal("2500.00"));

        when(studentRepository.findById(1)).thenReturn(Optional.of(student));
        when(invoiceRepository.existsByStudentIdAndAcademicYearAndTerm(1, "2026-2027", "TERM 1")).thenReturn(false);
        when(feeStructureRepository.findByClassIdAndAcademicYearAndTerm(2, "2026-2027", "TERM 1"))
                .thenReturn(List.of(fs1, fs2));
        when(invoiceRepository.save(any(Invoice.class))).thenAnswer(inv -> {
            Invoice i = inv.getArgument(0);
            i.setInvoiceId(50);
            return i;
        });

        Invoice result = invoiceService.generateInvoice(1, "2026-2027", "TERM 1", 1);
        assertEquals(new BigDecimal("12500.00"), result.getTotalAmount());
        assertEquals("UNPAID", result.getStatus());
        verify(invoiceItemRepository).saveAll(anyList());
    }

    @Test
    void generateInvoiceThrowsDuplicateWhenExists() {
        when(studentRepository.findById(1)).thenReturn(Optional.of(new Student()));
        when(invoiceRepository.existsByStudentIdAndAcademicYearAndTerm(1, "2026-2027", "TERM 1")).thenReturn(true);

        assertThrows(DuplicateResourceException.class,
                () -> invoiceService.generateInvoice(1, "2026-2027", "TERM 1", 1));
    }

    @Test
    void generateInvoiceThrowsNotFoundForMissingStudent() {
        when(studentRepository.findById(99)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class,
                () -> invoiceService.generateInvoice(99, "2026-2027", "TERM 1", 1));
    }
}

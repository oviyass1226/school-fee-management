package com.school.backend.service;

import com.school.backend.dto.FeeStructureRequest;
import com.school.backend.entity.FeeStructure;
import com.school.backend.exception.BusinessException;
import com.school.backend.exception.DuplicateResourceException;
import com.school.backend.repository.FeeCategoryRepository;
import com.school.backend.repository.FeeStructureRepository;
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
class FeeServiceTest {

    @Mock
    private FeeCategoryRepository categoryRepository;
    @Mock
    private FeeStructureRepository structureRepository;

    @InjectMocks
    private FeeService feeService;

    @Test
    void createFeeStructureSucceeds() {
        FeeStructureRequest req = new FeeStructureRequest();
        req.setClassId(1);
        req.setFeeCategoryId(1);
        req.setAcademicYear("2026-2027");
        req.setTerm("TERM 2");
        req.setAmount(new BigDecimal("5000.00"));

        FeeStructure saved = new FeeStructure();
        saved.setFeeStructureId(20);
        saved.setAmount(new BigDecimal("5000.00"));

        when(structureRepository.findByClassIdAndAcademicYearAndTerm(1, "2026-2027", "TERM 2")).thenReturn(List.of());
        when(structureRepository.save(any())).thenReturn(saved);
        when(structureRepository.findById(20)).thenReturn(Optional.of(saved));

        FeeStructure result = feeService.createFeeStructure(req);
        assertEquals(20, result.getFeeStructureId());
    }

    @Test
    void createFeeStructureRejectsNegativeAmount() {
        FeeStructureRequest req = new FeeStructureRequest();
        req.setAmount(new BigDecimal("-10.00"));
        assertThrows(BusinessException.class, () -> feeService.createFeeStructure(req));
    }

    @Test
    void createFeeStructureRejectsDuplicate() {
        FeeStructureRequest req = new FeeStructureRequest();
        req.setClassId(1);
        req.setFeeCategoryId(1);
        req.setAcademicYear("2026-2027");
        req.setTerm("TERM 1");
        req.setAmount(new BigDecimal("1000.00"));

        FeeStructure existing = new FeeStructure();
        existing.setFeeCategoryId(1);
        when(structureRepository.findByClassIdAndAcademicYearAndTerm(1, "2026-2027", "TERM 1"))
                .thenReturn(List.of(existing));

        assertThrows(DuplicateResourceException.class, () -> feeService.createFeeStructure(req));
    }
}

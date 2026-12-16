package com.school.backend.service;

import com.school.backend.dto.FeeStructureRequest;
import com.school.backend.entity.FeeCategory;
import com.school.backend.entity.FeeStructure;
import com.school.backend.exception.BusinessException;
import com.school.backend.exception.DuplicateResourceException;
import com.school.backend.exception.ResourceNotFoundException;
import com.school.backend.repository.FeeCategoryRepository;
import com.school.backend.repository.FeeStructureRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FeeService {

    private final FeeCategoryRepository categoryRepository;
    private final FeeStructureRepository structureRepository;

    public FeeService(FeeCategoryRepository categoryRepository,
                      FeeStructureRepository structureRepository) {
        this.categoryRepository = categoryRepository;
        this.structureRepository = structureRepository;
    }

    public List<FeeCategory> getAllCategories() {
        return categoryRepository.findAll();
    }

    public List<FeeStructure> getAllFeeStructures() {
        return structureRepository.findAll();
    }

    @Transactional
    public FeeStructure createFeeStructure(FeeStructureRequest request) {
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException("Fee amount must be zero or positive.");
        }
        boolean exists = !structureRepository
                .findByClassIdAndAcademicYearAndTerm(
                        request.getClassId(),
                        request.getAcademicYear().trim(),
                        request.getTerm().trim())
                .stream()
                .filter(fs -> fs.getFeeCategoryId().equals(request.getFeeCategoryId()))
                .toList()
                .isEmpty();
        if (exists) {
            throw new DuplicateResourceException(
                    "Fee structure already exists for classId=" + request.getClassId()
                            + ", categoryId=" + request.getFeeCategoryId()
                            + ", year=" + request.getAcademicYear()
                            + ", term=" + request.getTerm());
        }

        FeeStructure feeStructure = new FeeStructure();
        feeStructure.setClassId(request.getClassId());
        feeStructure.setFeeCategoryId(request.getFeeCategoryId());
        feeStructure.setAcademicYear(request.getAcademicYear().trim());
        feeStructure.setAmount(request.getAmount());
        feeStructure.setTerm(request.getTerm().trim());

        FeeStructure saved = structureRepository.save(feeStructure);
        return structureRepository.findById(saved.getFeeStructureId())
                .orElseThrow(() -> new ResourceNotFoundException("Fee structure not found"));
    }
}

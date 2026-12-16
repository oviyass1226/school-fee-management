package com.school.backend.controller;

import com.school.backend.dto.FeeCategoryResponse;
import com.school.backend.dto.FeeStructureRequest;
import com.school.backend.dto.FeeStructureResponse;
import com.school.backend.entity.FeeStructure;
import com.school.backend.service.FeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fees")
@CrossOrigin(origins = "*")
public class FeeController {

    private final FeeService feeService;

    public FeeController(FeeService feeService) {
        this.feeService = feeService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','FEE_COLLECTION_STAFF')")
    @GetMapping("/categories")
    public List<FeeCategoryResponse> getCategories() {
        return feeService.getAllCategories().stream()
                .map(category -> new FeeCategoryResponse(
                        category.getFeeCategoryId(),
                        category.getCategoryName(),
                        category.getDescription()
                ))
                .toList();
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','FEE_COLLECTION_STAFF')")
    @GetMapping("/structures")
    public List<FeeStructureResponse> getFeeStructures() {
        return feeService.getAllFeeStructures().stream()
                .map(this::convertToResponse)
                .toList();
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT')")
    @PostMapping("/structures")
    public ResponseEntity<FeeStructureResponse> addFeeStructure(
            @Valid @RequestBody FeeStructureRequest request) {
        FeeStructure saved = feeService.createFeeStructure(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToResponse(saved));
    }

    private FeeStructureResponse convertToResponse(FeeStructure fee) {
        return new FeeStructureResponse(
                fee.getFeeStructureId(),
                fee.getClassId(),
                fee.getSchoolClass() != null ? fee.getSchoolClass().getClassName() : null,
                fee.getFeeCategoryId(),
                fee.getFeeCategory() != null ? fee.getFeeCategory().getCategoryName() : null,
                fee.getAcademicYear(),
                fee.getAmount(),
                fee.getTerm()
        );
    }
}

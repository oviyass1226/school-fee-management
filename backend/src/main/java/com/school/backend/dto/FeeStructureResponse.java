package com.school.backend.dto;

import java.math.BigDecimal;

public class FeeStructureResponse {

    private Integer feeStructureId;
    private Integer classId;
    private String className;
    private Integer feeCategoryId;
    private String categoryName;
    private String academicYear;
    private BigDecimal amount;
    private String term;

    public FeeStructureResponse(
            Integer feeStructureId,
            Integer classId,
            String className,
            Integer feeCategoryId,
            String categoryName,
            String academicYear,
            BigDecimal amount,
            String term) {

        this.feeStructureId = feeStructureId;
        this.classId = classId;
        this.className = className;
        this.feeCategoryId = feeCategoryId;
        this.categoryName = categoryName;
        this.academicYear = academicYear;
        this.amount = amount;
        this.term = term;
    }

    public Integer getFeeStructureId() { return feeStructureId; }
    public Integer getClassId() { return classId; }
    public String getClassName() { return className; }
    public Integer getFeeCategoryId() { return feeCategoryId; }
    public String getCategoryName() { return categoryName; }
    public String getAcademicYear() { return academicYear; }
    public BigDecimal getAmount() { return amount; }
    public String getTerm() { return term; }
}
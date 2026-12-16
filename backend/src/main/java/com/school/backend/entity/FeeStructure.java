
package com.school.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "fee_structures")
public class FeeStructure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fee_structure_id")
    private Integer feeStructureId;

    @Column(name = "class_id", nullable = false)
    private Integer classId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "class_id",
            insertable = false,
            updatable = false
    )
    private SchoolClass schoolClass;

    @Column(name = "fee_category_id", nullable = false)
    private Integer feeCategoryId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "fee_category_id",
            insertable = false,
            updatable = false
    )
    private FeeCategory feeCategory;

    @Column(name = "academic_year", nullable = false, length = 20)
    private String academicYear;

    @Column(name = "amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(name = "term", nullable = false, length = 30)
    private String term;

    public FeeStructure() {
    }

    public Integer getFeeStructureId() {
        return feeStructureId;
    }

    public void setFeeStructureId(Integer feeStructureId) {
        this.feeStructureId = feeStructureId;
    }

    public Integer getClassId() {
        return classId;
    }

    public void setClassId(Integer classId) {
        this.classId = classId;
    }

    public SchoolClass getSchoolClass() {
        return schoolClass;
    }

    public Integer getFeeCategoryId() {
        return feeCategoryId;
    }

    public void setFeeCategoryId(Integer feeCategoryId) {
        this.feeCategoryId = feeCategoryId;
    }

    public FeeCategory getFeeCategory() {
        return feeCategory;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        this.term = term;
    }
}


package com.school.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "concessions")
public class Concession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "concession_id")
    private Integer concessionId;

    @NotNull(message = "Student ID is required")
    @Column(name = "student_id", nullable = false)
    private Integer studentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", insertable = false, updatable = false)
    private Student student;

    @Column(name = "approved_by")
    private Integer approvedBy;

    @NotBlank(message = "Concession type is required")
    @Column(name = "concession_type", nullable = false, length = 30)
    private String concessionType;

    @NotNull(message = "Concession value is required")
    @DecimalMin(value = "0.01", message = "Concession must be greater than zero")
    @DecimalMax(value = "100.00", message = "Concession cannot exceed 100 percent")
    @Column(name = "concession_value", nullable = false, precision = 10, scale = 2)
    private BigDecimal concessionValue;

    @Size(max = 255, message = "Reason cannot exceed 255 characters")
    @Column(name = "reason", length = 255)
    private String reason;

    @Column(name = "approval_status", length = 30)
    private String approvalStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by", insertable = false, updatable = false)
    private User approver;

    public User getApprover() {
        return approver;
    }

    public Concession() {
    }

    public Integer getConcessionId() { return concessionId; }
    public void setConcessionId(Integer concessionId) { this.concessionId = concessionId; }

    public Integer getStudentId() { return studentId; }
    public void setStudentId(Integer studentId) { this.studentId = studentId; }

    public Student getStudent() { return student; }

    public Integer getApprovedBy() { return approvedBy; }
    public void setApprovedBy(Integer approvedBy) { this.approvedBy = approvedBy; }

    public String getConcessionType() { return concessionType; }
    public void setConcessionType(String concessionType) { this.concessionType = concessionType; }

    public BigDecimal getConcessionValue() { return concessionValue; }
    public void setConcessionValue(BigDecimal concessionValue) { this.concessionValue = concessionValue; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public String getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(String approvalStatus) { this.approvalStatus = approvalStatus; }
}


package com.school.backend.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Size;

public class ConcessionRequest {

    @NotNull(message = "Student ID is required")
    private Integer studentId;

    @NotBlank(message = "Concession type is required")
    @Size(max = 30, message = "Concession type cannot exceed 30 characters")
    private String concessionType;

    @NotNull(message = "Concession value is required")
    @DecimalMin(value = "0.01", message = "Concession must be greater than zero")
    @DecimalMax(value = "100.00", message = "Concession cannot exceed 100 percent")
    private BigDecimal concessionValue;

    @Size(max = 255, message = "Reason cannot exceed 255 characters")
    private String reason;

    public Integer getStudentId() { return studentId; }
    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public String getConcessionType() { return concessionType; }
    public void setConcessionType(String concessionType) {
        this.concessionType = concessionType;
    }

    public BigDecimal getConcessionValue() { return concessionValue; }
    public void setConcessionValue(BigDecimal concessionValue) {
        this.concessionValue = concessionValue;
    }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}


package com.school.backend.dto;

import java.math.BigDecimal;

public class ConcessionResponse {

    private Integer concessionId;
    private Integer studentId;
    private String studentName;
    private Integer approvedBy;
    private String approverName;
    private String concessionType;
    private BigDecimal concessionValue;
    private String reason;
    private String approvalStatus;

    public ConcessionResponse(
            Integer concessionId,
            Integer studentId,
            String studentName,
            Integer approvedBy,
            String approverName,
            String concessionType,
            BigDecimal concessionValue,
            String reason,
            String approvalStatus) {

        this.concessionId = concessionId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.approvedBy = approvedBy;
        this.approverName = approverName;
        this.concessionType = concessionType;
        this.concessionValue = concessionValue;
        this.reason = reason;
        this.approvalStatus = approvalStatus;
    }

    public Integer getConcessionId() { return concessionId; }
    public Integer getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public Integer getApprovedBy() { return approvedBy; }
    public String getApproverName() { return approverName; }
    public String getConcessionType() { return concessionType; }
    public BigDecimal getConcessionValue() { return concessionValue; }
    public String getReason() { return reason; }
    public String getApprovalStatus() { return approvalStatus; }
}

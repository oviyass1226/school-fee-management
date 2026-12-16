
package com.school.backend.dto;

import java.time.LocalDate;

public class StudentResponse {

    private Integer studentId;
    private String admissionNumber;
    private String studentName;
    private LocalDate dateOfBirth;
    private String gender;
    private Integer classId;
    private String className;
    private String academicYear;
    private Boolean active;

    public StudentResponse() {
    }

    public StudentResponse(
            Integer studentId,
            String admissionNumber,
            String studentName,
            LocalDate dateOfBirth,
            String gender,
            Integer classId,
            String className,
            String academicYear,
            Boolean active) {

        this.studentId = studentId;
        this.admissionNumber = admissionNumber;
        this.studentName = studentName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.classId = classId;
        this.className = className;
        this.academicYear = academicYear;
        this.active = active;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public String getAdmissionNumber() {
        return admissionNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public Integer getClassId() {
        return classId;
    }

    public String getClassName() {
        return className;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public Boolean getActive() {
        return active;
    }
}

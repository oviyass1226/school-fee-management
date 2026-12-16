package com.school.backend.controller;

import com.school.backend.dto.StudentRequest;
import com.school.backend.dto.StudentResponse;
import com.school.backend.entity.Student;
import com.school.backend.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','FEE_COLLECTION_STAFF')")
    @GetMapping
    public Page<StudentResponse> getAllStudents(
            @RequestParam(required = false) String search,
            @PageableDefault(size = 20, sort = "studentId") Pageable pageable) {
        return studentService.getStudents(search, pageable).map(this::convertToResponse);
    }

    @PreAuthorize("@parentAccess.canAccessStudent(authentication, #id)")
    @GetMapping("/{id}")
    public StudentResponse getStudentById(@PathVariable Integer id) {
        return convertToResponse(studentService.getStudentById(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<StudentResponse> addStudent(@Valid @RequestBody StudentRequest request) {
        Student saved = studentService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToResponse(saved));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public StudentResponse updateStudent(
            @PathVariable Integer id,
            @Valid @RequestBody StudentRequest request) {
        return convertToResponse(studentService.updateStudent(id, request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    private StudentResponse convertToResponse(Student student) {
        String className = student.getSchoolClass() != null ? student.getSchoolClass().getClassName() : null;
        return new StudentResponse(
                student.getStudentId(),
                student.getAdmissionNumber(),
                student.getStudentName(),
                student.getDateOfBirth(),
                student.getGender(),
                student.getClassId(),
                className,
                student.getAcademicYear(),
                student.getActive()
        );
    }
}

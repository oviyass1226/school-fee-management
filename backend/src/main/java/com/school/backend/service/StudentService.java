package com.school.backend.service;

import com.school.backend.dto.StudentRequest;
import com.school.backend.entity.Student;
import com.school.backend.exception.DuplicateResourceException;
import com.school.backend.exception.ResourceNotFoundException;
import com.school.backend.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Page<Student> getStudents(String search, Pageable pageable) {
        if (search != null && !search.isBlank()) {
            String term = search.trim();
            return studentRepository
                    .findByStudentNameContainingIgnoreCaseOrAdmissionNumberContainingIgnoreCase(term, term, pageable);
        }
        return studentRepository.findAll(pageable);
    }

    public Student getStudentById(Integer id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + id));
    }

    @Transactional
    public Student createStudent(StudentRequest request) {
        if (studentRepository.existsByAdmissionNumber(request.getAdmissionNumber())) {
            throw new DuplicateResourceException("Admission number already exists: " + request.getAdmissionNumber());
        }
        Student student = new Student();
        applyFields(student, request);
        Student saved = studentRepository.save(student);
        return getStudentById(saved.getStudentId());
    }

    @Transactional
    public Student updateStudent(Integer id, StudentRequest request) {
        Student student = getStudentById(id);
        if (studentRepository.existsByAdmissionNumberAndStudentIdNot(request.getAdmissionNumber(), id)) {
            throw new DuplicateResourceException("Admission number already exists: " + request.getAdmissionNumber());
        }
        applyFields(student, request);
        studentRepository.save(student);
        return getStudentById(id);
    }

    @Transactional
    public void deleteStudent(Integer id) {
        Student student = getStudentById(id);
        studentRepository.delete(student);
    }

    private void applyFields(Student student, StudentRequest request) {
        student.setAdmissionNumber(request.getAdmissionNumber().trim());
        student.setStudentName(request.getStudentName().trim());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setGender(request.getGender());
        student.setClassId(request.getClassId());
        student.setAcademicYear(request.getAcademicYear().trim());
        student.setActive(request.getActive() != null ? request.getActive() : Boolean.TRUE);
    }
}

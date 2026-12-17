package com.hcl.assignment6.service;

import com.hcl.assignment6.dto.StudentPatchRequest;
import com.hcl.assignment6.dto.StudentRequest;
import com.hcl.assignment6.dto.StudentResponse;
import com.hcl.assignment6.entity.Student;
import com.hcl.assignment6.exception.DuplicateResourceException;
import com.hcl.assignment6.exception.ResourceNotFoundException;
import com.hcl.assignment6.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<StudentResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public StudentResponse getById(Long id) {
        return toResponse(findOrThrow(id));
    }

    @Transactional
    public StudentResponse create(StudentRequest req) {
        if (repository.existsByRollNumber(req.rollNumber().trim())) {
            throw new DuplicateResourceException("Roll number already exists: " + req.rollNumber());
        }
        Student s = new Student();
        s.setRollNumber(req.rollNumber().trim());
        s.setName(req.name().trim());
        s.setEmail(req.email().trim());
        s.setDepartment(req.department().trim());
        s.setGpa(req.gpa());
        return toResponse(repository.save(s));
    }

    @Transactional
    public StudentResponse update(Long id, StudentRequest req) {
        Student s = findOrThrow(id);
        if (repository.existsByRollNumberAndIdNot(req.rollNumber().trim(), id)) {
            throw new DuplicateResourceException("Roll number already exists: " + req.rollNumber());
        }
        s.setRollNumber(req.rollNumber().trim());
        s.setName(req.name().trim());
        s.setEmail(req.email().trim());
        s.setDepartment(req.department().trim());
        s.setGpa(req.gpa());
        return toResponse(repository.save(s));
    }

    @Transactional
    public StudentResponse patch(Long id, StudentPatchRequest req) {
        Student s = findOrThrow(id);
        if (req.name() != null && !req.name().isBlank()) s.setName(req.name().trim());
        if (req.email() != null && !req.email().isBlank()) s.setEmail(req.email().trim());
        if (req.department() != null && !req.department().isBlank()) s.setDepartment(req.department().trim());
        if (req.gpa() != null) s.setGpa(req.gpa());
        return toResponse(repository.save(s));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(findOrThrow(id));
    }

    private Student findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + id));
    }

    private StudentResponse toResponse(Student s) {
        return new StudentResponse(s.getId(), s.getRollNumber(), s.getName(), s.getEmail(), s.getDepartment(), s.getGpa());
    }
}

package com.school.backend.repository;

import com.school.backend.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Override
    @EntityGraph(attributePaths = "schoolClass")
    List<Student> findAll();

    @Override
    @EntityGraph(attributePaths = "schoolClass")
    Page<Student> findAll(Pageable pageable);

    @EntityGraph(attributePaths = "schoolClass")
    Page<Student> findByStudentNameContainingIgnoreCaseOrAdmissionNumberContainingIgnoreCase(
            String studentName, String admissionNumber, Pageable pageable);

    @Override
    @EntityGraph(attributePaths = "schoolClass")
    Optional<Student> findById(Integer id);

    boolean existsByAdmissionNumber(String admissionNumber);

    boolean existsByAdmissionNumberAndStudentIdNot(String admissionNumber, Integer studentId);
}

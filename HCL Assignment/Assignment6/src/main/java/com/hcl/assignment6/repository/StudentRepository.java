package com.hcl.assignment6.repository;

import com.hcl.assignment6.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByRollNumber(String rollNumber);
    boolean existsByRollNumberAndIdNot(String rollNumber, Long id);
}

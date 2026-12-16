
package com.school.backend.repository;

import com.school.backend.entity.Invoice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;
import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {

    @Override
    @EntityGraph(attributePaths = {
            "student",
            "invoiceItems",
            "invoiceItems.feeCategory"
    })
    List<Invoice> findAll();

    @Override
    @EntityGraph(attributePaths = {
            "student",
            "invoiceItems",
            "invoiceItems.feeCategory"
    })
    Optional<Invoice> findById(Integer id);

    @EntityGraph(attributePaths = {
            "student",
            "invoiceItems",
            "invoiceItems.feeCategory"
    })
    List<Invoice> findByStudentId(Integer studentId);

    boolean existsByStudentIdAndAcademicYearAndTerm(
            Integer studentId,
            String academicYear,
            String term
    );
}

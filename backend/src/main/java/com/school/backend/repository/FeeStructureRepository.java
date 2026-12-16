
package com.school.backend.repository;

import com.school.backend.entity.FeeStructure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;

public interface FeeStructureRepository
        extends JpaRepository<FeeStructure, Integer> {

    @Override
    @EntityGraph(attributePaths = {"schoolClass", "feeCategory"})
    List<FeeStructure> findAll();

    List<FeeStructure> findByClassIdAndAcademicYearAndTerm(
            Integer classId,
            String academicYear,
            String term
    );
}

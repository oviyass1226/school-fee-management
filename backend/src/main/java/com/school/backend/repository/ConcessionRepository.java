
package com.school.backend.repository;

import com.school.backend.entity.Concession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;
import java.util.Optional;

public interface ConcessionRepository extends JpaRepository<Concession, Integer> {

    @Override
    @EntityGraph(attributePaths = {"student", "approver"})
    List<Concession> findAll();

    @Override
    @EntityGraph(attributePaths = {"student", "approver"})
    Optional<Concession> findById(Integer id);
}


package com.school.backend.repository;

import com.school.backend.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    @Override
    @EntityGraph(attributePaths = {
            "invoice",
            "invoice.student"
    })
    List<Payment> findAll();

    @Override
    @EntityGraph(attributePaths = {
            "invoice",
            "invoice.student"
    })
    Optional<Payment> findById(Integer id);

    boolean existsByTransactionReference(String transactionReference);
}

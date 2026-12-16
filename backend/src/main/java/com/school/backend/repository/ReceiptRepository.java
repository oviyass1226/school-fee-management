
package com.school.backend.repository;

import com.school.backend.entity.Receipt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;
import java.util.Optional;

public interface ReceiptRepository extends JpaRepository<Receipt, Integer> {

    @Override
    @EntityGraph(attributePaths = {
            "payment",
            "payment.invoice",
            "payment.invoice.student"
    })
    List<Receipt> findAll();

    @Override
    @EntityGraph(attributePaths = {
            "payment",
            "payment.invoice",
            "payment.invoice.student"
    })
    Optional<Receipt> findById(Integer id);

    @EntityGraph(attributePaths = {
            "payment",
            "payment.invoice",
            "payment.invoice.student"
    })
    Optional<Receipt> findByReceiptNumber(String receiptNumber);

    @EntityGraph(attributePaths = {
            "payment",
            "payment.invoice",
            "payment.invoice.student"
    })
    Optional<Receipt> findByPaymentId(Integer paymentId);
}

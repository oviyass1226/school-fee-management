
package com.school.backend.repository;

import com.school.backend.entity.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;

public interface InvoiceItemRepository
        extends JpaRepository<InvoiceItem, Integer> {

    @EntityGraph(attributePaths = "feeCategory")
    List<InvoiceItem> findByInvoiceId(Integer invoiceId);
}

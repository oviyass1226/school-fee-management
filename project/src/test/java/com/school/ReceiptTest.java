
package com.school;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ReceiptTest {

    @Test
    void shouldBuildReceiptSuccessfully() {
        LocalDateTime date = LocalDateTime.now();

        Receipt receipt = new Receipt.Builder()
                .receiptId("REC101")
                .invoiceId("INV101")
                .amount(new BigDecimal("5000"))
                .paymentDate(date)
                .build();

        assertEquals("REC101", receipt.getReceiptId());
        assertEquals("INV101", receipt.getInvoiceId());
        assertEquals(
                0,
                receipt.getAmount().compareTo(new BigDecimal("5000"))
        );
        assertEquals(date, receipt.getPaymentDate());
    }

    @Test
    void shouldRejectInvalidReceipt() {
        assertThrows(IllegalArgumentException.class, () ->
                new Receipt.Builder()
                        .receiptId("REC101")
                        .invoiceId("INV101")
                        .amount(BigDecimal.ZERO)
                        .paymentDate(LocalDateTime.now())
                        .build()
        );
    }
}

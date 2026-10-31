
package com.school;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DefaulterQueueTest {

    private Invoice createInvoice(String invoiceId) {
        Student student = new Student(
                "S101", "Arun", "10-A"
        );

        return new Invoice(invoiceId, student, "Term 1");
    }

    @Test
    void shouldAddUnpaidInvoice() {
        DefaulterQueue queue = new DefaulterQueue();

        queue.addInvoice(createInvoice("INV101"));

        assertEquals(1, queue.getDefaulterCount());
    }

    @Test
    void shouldReturnInvoicesInFifoOrder() {
        DefaulterQueue queue = new DefaulterQueue();

        Invoice first = createInvoice("INV101");
        Invoice second = createInvoice("INV102");

        queue.addInvoice(first);
        queue.addInvoice(second);

        assertSame(first, queue.getNextDefaulter());
        assertSame(second, queue.getNextDefaulter());
        assertTrue(queue.isEmpty());
    }

    @Test
    void shouldNotAddSameInvoiceTwice() {
        DefaulterQueue queue = new DefaulterQueue();
        Invoice invoice = createInvoice("INV101");

        queue.addInvoice(invoice);
        queue.addInvoice(invoice);

        assertEquals(1, queue.getDefaulterCount());
    }

    @Test
    void shouldRejectNullInvoice() {
        DefaulterQueue queue = new DefaulterQueue();

        assertThrows(
                IllegalArgumentException.class,
                () -> queue.addInvoice(null)
        );
    }

    @Test
    void shouldNotAddPaidInvoice() {
        DefaulterQueue queue = new DefaulterQueue();
        Invoice invoice = createInvoice("INV101");

        invoice.addFeeHead(
                new FeeHead(
                        "Tuition",
                        new java.math.BigDecimal("1000")
                )
        );
        invoice.recordPayment(
                new java.math.BigDecimal("1000")
        );

        queue.addInvoice(invoice);

        assertEquals(0, queue.getDefaulterCount());
    }
}

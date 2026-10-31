
package com.school;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentServiceTest {

    private Invoice createInvoice() {
        Student student = new Student(
                "S101", "Arun", "10-A"
        );

        Invoice invoice = new Invoice(
                "INV101", student, "Term 1"
        );

        invoice.addFeeHead(
                new FeeHead("Tuition", new BigDecimal("20000"))
        );

        return invoice;
    }

    @Test
    void shouldRecordSuccessfulPayment() throws InvalidPaymentException {
        Invoice invoice = createInvoice();
        PaymentService service =
                new PaymentService(new MockPaymentProcessor());

        boolean result = service.makePayment(
                invoice, new BigDecimal("5000")
        );

        assertTrue(result);
        assertEquals(
                0,
                invoice.getAmountPaid().compareTo(new BigDecimal("5000"))
        );
        assertEquals(
                0,
                invoice.getBalance().compareTo(new BigDecimal("15000"))
        );
        assertEquals(InvoiceStatus.PARTIALLY_PAID, invoice.getStatus());
    }

    @Test
    void shouldMarkInvoicePaidWhenFullAmountIsPaid()
            throws InvalidPaymentException {
        Invoice invoice = createInvoice();
        PaymentService service =
                new PaymentService(new MockPaymentProcessor());

        service.makePayment(invoice, new BigDecimal("20000"));

        assertEquals(InvoiceStatus.PAID, invoice.getStatus());
        assertEquals(
                0, invoice.getBalance().compareTo(BigDecimal.ZERO)
        );
    }

    @Test
    void shouldRejectPaymentAboveBalance() {
        Invoice invoice = createInvoice();
        PaymentService service =
                new PaymentService(new MockPaymentProcessor());

        assertThrows(InvalidPaymentException.class, () ->
                service.makePayment(invoice, new BigDecimal("25000"))
        );

        assertEquals(
                0, invoice.getAmountPaid().compareTo(BigDecimal.ZERO)
        );
    }
    
@Test
void shouldGenerateReceiptAfterSuccessfulPayment()
        throws InvalidPaymentException {

    Invoice invoice = createInvoice();

    PaymentService service =
            new PaymentService(new MockPaymentProcessor());

    service.makePayment(invoice, new BigDecimal("5000"));

    assertEquals(1, service.getReceipts().size());

    Receipt receipt = service.getReceipts().get(0);

    assertEquals("INV101", receipt.getInvoiceId());
    assertEquals(
            0,
            receipt.getAmount().compareTo(new BigDecimal("5000"))
    );
}

}

package com.day38.payment;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class PaymentLabTest {

    @Autowired
    private PaymentProcessorService paymentProcessorService;

    @Test
    void processesCardAndUpiUsingStrategyMapAndFactory() {
        PaymentReceipt card = paymentProcessorService.process("card", new BigDecimal("150.00"));
        PaymentReceipt upi = paymentProcessorService.process("UPI", new BigDecimal("75.50"));

        assertEquals("CARD", card.getProvider());
        assertEquals("SUCCESS", card.getStatus());
        assertNotNull(card.getReceiptId());

        assertEquals("UPI", upi.getProvider());
        assertEquals(new BigDecimal("75.50"), upi.getAmount());
    }

    @Test
    void processesThirdPartyGatewayViaAdapter() {
        PaymentReceipt receipt = paymentProcessorService.process("GATEWAY", new BigDecimal("25.00"));

        assertEquals("GATEWAY", receipt.getProvider());
        assertTrue(receipt.getReceiptId().startsWith("EXT-2500"));
        assertEquals(new BigDecimal("25.00"), receipt.getAmount());
    }

    @Test
    void throwsOnUnsupportedModeOrInvalidAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> paymentProcessorService.process("CRYPTO", new BigDecimal("10.00")));
        assertThrows(IllegalArgumentException.class,
                () -> paymentProcessorService.process("CARD", BigDecimal.ZERO));
    }
}

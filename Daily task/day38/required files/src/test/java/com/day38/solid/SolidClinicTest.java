package com.day38.solid;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolidClinicTest {

    @Test
    void srpSeparatesCalculationAndFormatting() {
        var calc = new SrpInvoice.InvoiceCalculator();
        var fmt = new SrpInvoice.InvoiceFormatter();
        BigDecimal total = calc.calculateTotal(new BigDecimal("100.00"), new BigDecimal("0.10"));
        assertEquals("INVOICE TOTAL: 110.0000", fmt.format(total));
    }

    @Test
    void ocpSupportsNewDiscountPoliciesWithoutModification() {
        OcpDiscount.DiscountPolicy regular = new OcpDiscount.RegularDiscount();
        OcpDiscount.DiscountPolicy festive = new OcpDiscount.FestiveDiscount();
        assertEquals(0, new BigDecimal("95.00").compareTo(regular.apply(new BigDecimal("100"))));
        assertEquals(0, new BigDecimal("80.00").compareTo(festive.apply(new BigDecimal("100"))));
    }

    @Test
    void lspShapesComputeAreaIndependently() {
        LspShapes.Shape rect = new LspShapes.Rectangle(4, 5);
        LspShapes.Shape square = new LspShapes.Square(4);
        assertEquals(20, rect.area());
        assertEquals(16, square.area());
    }

    @Test
    void ispRobotsOnlyImplementWorkable() {
        IspWorkers.Workable robot = new IspWorkers.RobotWorker();
        IspWorkers.HumanWorker human = new IspWorkers.HumanWorker();
        assertEquals("Automated working", robot.work());
        assertEquals("Eating", human.eat());
    }

    @Test
    void dipNotificationDependsOnAbstraction() {
        DipNotification.MessageChannel channel = msg -> "SENT:" + msg;
        var service = new DipNotification.NotificationService(channel);
        assertEquals("SENT:Hello", service.notifyUser("Hello"));
    }
}

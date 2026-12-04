/**
 * Day 5 driver demonstrating runtime polymorphism (Payment hierarchy),
 * compile-time polymorphism (overloaded pay() methods), and interface dispatch (Refundable).
 */
public class PaymentDemo {

    public static void main(String[] args) {
        Payment card = new CardPayment("TXN-101", 4500.00, "Visa", "4821");
        Payment upi = new UpiPayment("TXN-102", 1800.00, "diya@okaxis");
        Payment cash = new CashPayment("TXN-103", 1200.00, "DESK-02");

        System.out.println("=== 1. Polymorphic Overloaded pay() Calls ===");
        card.pay();
        upi.pay("Tuition Fee - Term 1");
        cash.pay("INR", 200.00);

        System.out.println("\n=== 2. Refundable Interface Capability Check ===");
        Payment[] payments = {card, upi, cash};
        for (Payment p : payments) {
            if (p instanceof Refundable refundable) {
                System.out.println(p.getTransactionId() + " supports partial refund: "
                        + refundable.supportsPartialRefund());
                refundable.refund(500.00);
            } else {
                System.out.println(p.getTransactionId() + " (Cash) does not support automated electronic refund.");
            }
        }
    }
}

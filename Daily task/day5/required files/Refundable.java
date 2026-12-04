/**
 * Capability interface implemented by electronic payment methods that support refunds.
 */
public interface Refundable {

    void refund(double amount);

    default boolean supportsPartialRefund() {
        return true;
    }
}

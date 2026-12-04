/**
 * UPI payment supporting instant refunds via Refundable.
 */
public class UpiPayment extends Payment implements Refundable {

    private final String vpaId;

    public UpiPayment(String transactionId, double amount, String vpaId) {
        super(transactionId, amount);
        this.vpaId = vpaId;
    }

    @Override
    public void process() {
        System.out.printf("Processing UPI transfer from %s for %.2f...%n", vpaId, getAmount());
    }

    @Override
    public void refund(double amount) {
        if (amount <= 0 || amount > getAmount()) {
            throw new IllegalArgumentException("Invalid UPI refund amount: " + amount);
        }
        System.out.printf("  -> Instant UPI refund of %.2f sent to %s [%s]%n",
                amount, vpaId, getTransactionId());
    }
}

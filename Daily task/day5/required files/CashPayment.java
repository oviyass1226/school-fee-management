/**
 * Cash counter payment (does not implement electronic Refundable).
 */
public class CashPayment extends Payment {

    private final String counterCode;

    public CashPayment(String transactionId, double amount, String counterCode) {
        super(transactionId, amount);
        this.counterCode = counterCode;
    }

    @Override
    public void process() {
        System.out.printf("Collecting cash at counter %s for %.2f...%n", counterCode, getAmount());
    }
}

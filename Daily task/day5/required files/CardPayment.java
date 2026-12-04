/**
 * Card payment supporting refunds via Refundable.
 */
public class CardPayment extends Payment implements Refundable {

    private final String cardNetwork;
    private final String lastFourDigits;

    public CardPayment(String transactionId, double amount, String cardNetwork, String lastFourDigits) {
        super(transactionId, amount);
        this.cardNetwork = cardNetwork;
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public void process() {
        System.out.printf("Processing %s card (**** %s) for %.2f...%n",
                cardNetwork, lastFourDigits, getAmount());
    }

    @Override
    public void refund(double amount) {
        if (amount <= 0 || amount > getAmount()) {
            throw new IllegalArgumentException("Invalid card refund amount: " + amount);
        }
        System.out.printf("  -> Card refund of %.2f initiated to **** %s [%s]%n",
                amount, lastFourDigits, getTransactionId());
    }
}

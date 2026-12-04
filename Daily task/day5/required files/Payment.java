/**
 * Abstract base class representing a payment transaction.
 * Demonstrates inheritance, runtime polymorphism via abstract process(),
 * and compile-time polymorphism via overloaded pay() methods.
 */
public abstract class Payment {

    private final String transactionId;
    private final double amount;
    private boolean settled;

    protected Payment(String transactionId, double amount) {
        if (transactionId == null || transactionId.isBlank()) {
            throw new IllegalArgumentException("Transaction ID must not be blank.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be positive.");
        }
        this.transactionId = transactionId.trim();
        this.amount = amount;
        this.settled = false;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isSettled() {
        return settled;
    }

    protected void markSettled() {
        this.settled = true;
    }

    /**
     * Subclass-specific payment execution hook.
     */
    public abstract void process();

    /**
     * Overloaded pay() #1: Standard full-amount payment.
     */
    public final void pay() {
        process();
        markSettled();
        printSummary("Standard payment", amount, "INR");
    }

    /**
     * Overloaded pay() #2: Payment with a narration note.
     */
    public final void pay(String note) {
        process();
        markSettled();
        printSummary("Note: " + note, amount, "INR");
    }

    /**
     * Overloaded pay() #3: Payment with currency label and validated discount.
     */
    public final void pay(String currency, double discount) {
        if (discount < 0 || discount >= amount) {
            throw new IllegalArgumentException("Discount must be >= 0 and less than payment amount.");
        }
        double netAmount = amount - discount;
        process();
        markSettled();
        printSummary(String.format("Discount %.2f applied", discount), netAmount, currency);
    }

    private void printSummary(String detail, double payable, String currency) {
        System.out.printf("  [%s] Settled %s %.2f (%s)%n", transactionId, currency, payable, detail);
    }
}

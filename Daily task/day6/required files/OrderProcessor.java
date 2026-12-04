import java.util.HashMap;
import java.util.Map;

/**
 * Day 6 - Exception Handling:
 * Order Processor demonstrating custom checked/unchecked exceptions,
 * chained causes, multi-catch, and a finally audit block.
 */
public class OrderProcessor {

    private final Map<String, Integer> inventory = new HashMap<>();

    public OrderProcessor() {
        inventory.put("LAPTOP-01", 5);
        inventory.put("MOUSE-02", 20);
    }

    public void processOrder(String sku, String rawQty) throws InsufficientStockException {
        boolean success = false;
        try {
            int qty = parseQuantity(rawQty);
            int available = inventory.getOrDefault(sku, 0);
            if (qty > available) {
                throw new InsufficientStockException(
                        "Cannot fulfill " + qty + " units of " + sku + " (available: " + available + ")",
                        new IllegalStateException("Warehouse stock threshold exceeded for " + sku)
                );
            }
            inventory.put(sku, available - qty);
            success = true;
            System.out.println("Order fulfilled: " + sku + " x" + qty + " (remaining: " + (available - qty) + ")");
        } finally {
            System.out.println("  [AUDIT] SKU=" + sku + ", rawQty=" + rawQty + ", status=" + (success ? "SUCCESS" : "FAILED"));
        }
    }

    private int parseQuantity(String rawQty) {
        try {
            int qty = Integer.parseInt(rawQty.trim());
            if (qty <= 0) {
                throw new InvalidQuantityException("Quantity must be greater than zero: " + qty);
            }
            return qty;
        } catch (NumberFormatException ex) {
            throw new InvalidQuantityException("Invalid numeric quantity: '" + rawQty + "'", ex);
        }
    }

    public static void main(String[] args) {
        OrderProcessor processor = new OrderProcessor();
        String[][] orders = {
                {"MOUSE-02", "4"},
                {"LAPTOP-01", "10"},
                {"MOUSE-02", "abc"}
        };

        for (String[] order : orders) {
            try {
                processor.processOrder(order[0], order[1]);
            } catch (InsufficientStockException | InvalidQuantityException e) {
                System.out.println("Handled (" + e.getClass().getSimpleName() + "): " + e.getMessage());
                if (e.getCause() != null) {
                    System.out.println("  Caused by: " + e.getCause());
                }
                e.printStackTrace(System.out);
            }
            System.out.println();
        }
    }
}

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Day 13 - Functional Programming:
 * Product Filter Engine using composed Predicates, Function chains,
 * Consumer printing, Supplier defaults, and method references.
 */
public class ProductFilterEngine {

    public record Product(String name, String category, double price, boolean inStock) {
        public boolean isElectronics() {
            return "Electronics".equalsIgnoreCase(category);
        }

        public String summaryLine() {
            return String.format("%-20s | %-12s | INR %8.2f | InStock=%s", name, category, price, inStock);
        }
    }

    public static void main(String[] args) {
        List<Product> products = List.of(
                new Product("Mechanical Keyboard", "Electronics", 3499.00, true),
                new Product("USB-C Hub", "Electronics", 1299.00, true),
                new Product("Gaming Mouse", "Electronics", 2499.00, false),
                new Product("Office Chair", "Furniture", 8999.00, true),
                new Product("Webcam HD", "Electronics", 1999.00, true)
        );

        Predicate<Product> inStock = Product::inStock;
        Predicate<Product> isElectronics = Product::isElectronics;
        Predicate<Product> under3000 = p -> p.price() <= 3000.00;
        Predicate<Product> combinedFilter = inStock.and(isElectronics).and(under3000);

        Function<Product, String> toSummary = Product::summaryLine;
        Function<String, String> addTag = line -> "[MATCH] " + line;
        Function<Product, String> pipeline = toSummary.andThen(addTag);

        Consumer<String> printer = System.out::println;
        Supplier<Product> defaultProduct = () -> new Product("Default Item", "General", 0.0, false);

        System.out.println("=== Filtered Electronics (In Stock, <= 3000) ===");
        products.stream()
                .filter(combinedFilter)
                .map(pipeline)
                .forEach(printer);

        System.out.println("\nFallback Supplier Product: " + defaultProduct.get().summaryLine());
    }
}

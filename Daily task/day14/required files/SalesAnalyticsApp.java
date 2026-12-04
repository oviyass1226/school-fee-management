import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Day 14 - Streams API:
 * Sales Analytics over 1,000 orders + sequential vs parallel CPU-heavy timing.
 */
public class SalesAnalyticsApp {

    record Order(int id, String customer, String category, String product, double amount, boolean completed) {}

    public static void main(String[] args) {
        String[] categories = {"Electronics", "Books", "Home", "Fitness"};
        String[] products = {"Keyboard", "Novel", "Lamp", "Dumbbells", "Monitor", "Headphones"};
        String[] customers = {"Aarav", "Diya", "Karthik", "Meera", "Rohan", "Ananya", "Vikram", "Sneha"};
        Random rng = new Random(42);

        List<Order> orders = IntStream.rangeClosed(1, 1000)
                .mapToObj(i -> new Order(
                        i,
                        customers[rng.nextInt(customers.length)],
                        categories[rng.nextInt(categories.length)],
                        products[rng.nextInt(products.length)],
                        200 + rng.nextDouble() * 4800,
                        rng.nextDouble() > 0.2
                ))
                .toList();

        // 1. Revenue by category
        Map<String, Double> revenueByCategory = orders.stream()
                .collect(Collectors.groupingBy(Order::category, Collectors.summingDouble(Order::amount)));
        System.out.println("1. Revenue by Category: " + revenueByCategory);

        // 2. Top 3 customers by total spend
        List<Map.Entry<String, Double>> top3Customers = orders.stream()
                .collect(Collectors.groupingBy(Order::customer, Collectors.summingDouble(Order::amount)))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .toList();
        System.out.println("2. Top 3 Customers: " + top3Customers);

        // 3. Orders partitioned by status (completed vs pending)
        Map<Boolean, Long> partitioned = orders.stream()
                .collect(Collectors.partitioningBy(Order::completed, Collectors.counting()));
        System.out.println("3. Partitioned by completed: " + partitioned);

        // 4. Average basket size
        double avgBasket = orders.stream().mapToDouble(Order::amount).average().orElse(0.0);
        System.out.printf("4. Average Basket Size: %.2f%n", avgBasket);

        // 5. Comma-joined distinct product list
        String productList = orders.stream()
                .map(Order::product)
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "));
        System.out.println("5. Products: " + productList);

        // 6. Sequential vs parallel timing for a CPU-heavy map
        long t1 = System.nanoTime();
        double seqSum = orders.stream().mapToDouble(SalesAnalyticsApp::heavyTaxScore).sum();
        long seqMs = (System.nanoTime() - t1) / 1_000_000;

        long t2 = System.nanoTime();
        double parSum = orders.parallelStream().mapToDouble(SalesAnalyticsApp::heavyTaxScore).sum();
        long parMs = (System.nanoTime() - t2) / 1_000_000;

        System.out.printf("6. CPU-heavy map -> Sequential: %d ms (%.2f) | Parallel: %d ms (%.2f)%n",
                seqMs, seqSum, parMs, parSum);
    }

    private static double heavyTaxScore(Order o) {
        double acc = o.amount();
        for (int i = 0; i < 5_000; i++) {
            acc = Math.sqrt(acc * acc + 1.0001) - 0.00001;
        }
        return acc;
    }
}

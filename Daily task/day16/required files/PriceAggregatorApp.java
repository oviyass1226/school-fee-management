import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Day 16 - Concurrency Essentials:
 * Price Aggregator comparing sequential, ExecutorService + Callable,
 * and CompletableFuture.allOf with exceptionally error handling.
 */
public class PriceAggregatorApp {

    private static double fetchSupplier(String name, long delayMs, double price, boolean fail) {
        try {
            Thread.sleep(delayMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        if (fail) {
            throw new IllegalStateException(name + " timed out!");
        }
        return price;
    }

    public static void main(String[] args) throws Exception {
        // 1. Sequential
        long t1 = System.nanoTime();
        double s1 = fetchSupplier("Supplier-A", 1000, 1299.0, false);
        double s2 = fetchSupplier("Supplier-B", 1200, 1249.0, false);
        double s3 = fetchSupplier("Supplier-C", 1100, 1349.0, false);
        long seqMs = (System.nanoTime() - t1) / 1_000_000;
        System.out.printf("1. Sequential min=%.2f in %d ms%n", Math.min(s1, Math.min(s2, s3)), seqMs);

        // 2. ExecutorService + Callable
        long t2 = System.nanoTime();
        try (ExecutorService pool = Executors.newFixedThreadPool(3)) {
            List<Callable<Double>> tasks = List.of(
                    () -> fetchSupplier("Supplier-A", 1000, 1299.0, false),
                    () -> fetchSupplier("Supplier-B", 1200, 1249.0, false),
                    () -> fetchSupplier("Supplier-C", 1100, 1349.0, false)
            );
            List<Future<Double>> futures = pool.invokeAll(tasks);
            double minExec = Double.MAX_VALUE;
            for (Future<Double> f : futures) {
                minExec = Math.min(minExec, f.get());
            }
            long execMs = (System.nanoTime() - t2) / 1_000_000;
            System.out.printf("2. ExecutorService min=%.2f in %d ms%n", minExec, execMs);
        }

        // 3. CompletableFuture.allOf + exceptionally
        long t3 = System.nanoTime();
        CompletableFuture<Double> f1 = CompletableFuture.supplyAsync(() -> fetchSupplier("Supplier-A", 1000, 1299.0, false));
        CompletableFuture<Double> f2 = CompletableFuture.supplyAsync(() -> fetchSupplier("Supplier-B", 1200, 1249.0, true))
                .exceptionally(ex -> {
                    System.out.println("   Handled failure with exceptionally: " + ex.getCause().getMessage());
                    return Double.MAX_VALUE;
                });
        CompletableFuture<Double> f3 = CompletableFuture.supplyAsync(() -> fetchSupplier("Supplier-C", 1100, 1349.0, false));

        CompletableFuture.allOf(f1, f2, f3).join();
        double minCf = Math.min(f1.join(), Math.min(f2.join(), f3.join()));
        long cfMs = (System.nanoTime() - t3) / 1_000_000;
        System.out.printf("3. CompletableFuture.allOf min=%.2f in %d ms%n", minCf, cfMs);
    }
}

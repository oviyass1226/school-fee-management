import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/**
 * Day 9 - Generics & Try-With-Resources:
 * Pair<K,V>, Box<T extends Number>, <T extends Comparable<T>> max(),
 * wildcard methods, reading products.csv with try-with-resources,
 * and custom AutoCloseable showing LIFO close order.
 */
public class GenericToolkitApp {

    public record Pair<K, V>(K key, V value) {}

    public static final class Box<T extends Number> {
        private final T value;
        public Box(T value) { this.value = value; }
        public T getValue() { return value; }
        public double asDouble() { return value.doubleValue(); }
    }

    public static <T extends Comparable<T>> T max(List<T> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("List must not be empty.");
        }
        T best = items.get(0);
        for (T item : items) {
            if (item.compareTo(best) > 0) {
                best = item;
            }
        }
        return best;
    }

    // Upper-bounded wildcard (? extends Number)
    public static double sumNumbers(List<? extends Number> numbers) {
        double sum = 0;
        for (Number n : numbers) {
            sum += n.doubleValue();
        }
        return sum;
    }

    // Lower-bounded wildcard (? super Integer)
    public static void addDefaultIds(List<? super Integer> target) {
        target.add(101);
        target.add(102);
    }

    static final class ManagedResource implements AutoCloseable {
        private final String name;
        ManagedResource(String name) {
            this.name = name;
            System.out.println("  Opened: " + name);
        }
        @Override
        public void close() {
            System.out.println("  Closed: " + name);
        }
    }

    public static void main(String[] args) throws IOException {
        Pair<String, Integer> pair = new Pair<>("Java", 21);
        Box<Double> priceBox = new Box<>(1999.99);
        System.out.println("1. Pair<K,V>: " + pair + " | Box<Double>: " + priceBox.asDouble());
        System.out.println("2. Generic max(strings): " + max(List.of("Apple", "Orange", "Banana")));
        System.out.println("3. Wildcard sumNumbers : " + sumNumbers(List.of(10, 20.5, 30L)));

        List<Number> ids = new java.util.ArrayList<>();
        addDefaultIds(ids);
        System.out.println("4. Lower-bounded addDefaultIds: " + ids);

        String csvPath = args.length > 0 ? args[0] : "products.csv";
        System.out.println("\n5. Reading products.csv with try-with-resources:");
        try (BufferedReader reader = new BufferedReader(new FileReader(csvPath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("   " + line);
            }
        }

        System.out.println("\n6. Custom AutoCloseable close order (LIFO):");
        try (ManagedResource r1 = new ManagedResource("DB-Connection");
             ManagedResource r2 = new ManagedResource("File-Stream")) {
            System.out.println("  Using resources: " + r1.name + " & " + r2.name);
        }
    }
}

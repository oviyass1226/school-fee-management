import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Day 22 - AI Integration in Modern Java:
 * Verifies 3 Stream pipelines against a test dataset of known answers.
 */
public class StreamPipelinesVerification {

    record FeeInvoice(String id, String grade, double amount, boolean paid) {}

    public static void main(String[] args) {
        List<FeeInvoice> dataset = List.of(
                new FeeInvoice("INV-1", "Grade 8", 10000.0, true),
                new FeeInvoice("INV-2", "Grade 8", 12000.0, false),
                new FeeInvoice("INV-3", "Grade 9", 15000.0, true),
                new FeeInvoice("INV-4", "Grade 9", 17000.0, true),
                new FeeInvoice("INV-5", "Grade 10", 20000.0, false),
                new FeeInvoice("INV-6", "Grade 10", 22000.0, true)
        );

        // Pipeline 1: Total collected from paid invoices (Expected: 10000 + 15000 + 17000 + 22000 = 64000.0)
        double totalPaid = dataset.stream()
                .filter(FeeInvoice::paid)
                .mapToDouble(FeeInvoice::amount)
                .sum();
        assertClose("Pipeline 1 (Total Paid)", 64000.0, totalPaid);

        // Pipeline 2: Highest unpaid invoice (Expected: INV-5, 20000.0)
        FeeInvoice highestUnpaid = dataset.stream()
                .filter(inv -> !inv.paid())
                .max(Comparator.comparingDouble(FeeInvoice::amount))
                .orElseThrow(() -> new IllegalStateException("No unpaid invoices"));
        assertClose("Pipeline 2 (Highest Unpaid)", 20000.0, highestUnpaid.amount());

        // Pipeline 3: Average fee per grade (Expected: Grade 8=11000, Grade 9=16000, Grade 10=21000)
        Map<String, Double> avgByGrade = dataset.stream()
                .collect(Collectors.groupingBy(FeeInvoice::grade, Collectors.averagingDouble(FeeInvoice::amount)));
        assertClose("Pipeline 3 (Grade 8 Avg)", 11000.0, avgByGrade.get("Grade 8"));
        assertClose("Pipeline 3 (Grade 9 Avg)", 16000.0, avgByGrade.get("Grade 9"));
        assertClose("Pipeline 3 (Grade 10 Avg)", 21000.0, avgByGrade.get("Grade 10"));

        System.out.println("All 3 Stream pipelines verified against known answers!");
    }

    private static void assertClose(String label, double expected, double actual) {
        boolean ok = Math.abs(expected - actual) < 0.001;
        System.out.printf("%-30s | Expected: %8.2f | Actual: %8.2f | %s%n",
                label, expected, actual, ok ? "PASS" : "FAIL");
        if (!ok) {
            throw new AssertionError(label + " failed!");
        }
    }
}

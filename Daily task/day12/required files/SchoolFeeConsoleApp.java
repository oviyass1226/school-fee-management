import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Day 12 - Assessment 1 (A1 Core Java):
 * Plain Java console app implementing 2 core flows of the School Fee Management System:
 *  Flow 1: Student Registration + Fee Structure & Invoice Generation
 *  Flow 2: Payment Processing + Balance Update & Receipt Generation
 */
public class SchoolFeeConsoleApp {

    record FeeItem(String head, BigDecimal amount) {}
    record Student(String id, String name, String grade) {}

    static final class Invoice {
        private final String invoiceId;
        private final Student student;
        private final List<FeeItem> items;
        private final BigDecimal totalAmount;
        private BigDecimal paidAmount = BigDecimal.ZERO;

        Invoice(String invoiceId, Student student, List<FeeItem> items) {
            this.invoiceId = invoiceId;
            this.student = student;
            this.items = items;
            this.totalAmount = items.stream()
                    .map(FeeItem::amount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }

        BigDecimal getBalance() { return totalAmount.subtract(paidAmount); }

        void applyPayment(BigDecimal amount) {
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Payment must be positive.");
            }
            if (amount.compareTo(getBalance()) > 0) {
                throw new IllegalArgumentException("Payment exceeds outstanding balance: " + getBalance());
            }
            paidAmount = paidAmount.add(amount);
        }

        String getStatus() {
            if (paidAmount.compareTo(BigDecimal.ZERO) == 0) return "UNPAID";
            return getBalance().compareTo(BigDecimal.ZERO) == 0 ? "PAID" : "PARTIALLY_PAID";
        }
    }

    public static void main(String[] args) {
        Map<String, Invoice> invoices = new LinkedHashMap<>();

        // Flow 1: Student Registration & Invoice Generation
        Student s1 = new Student("STU-101", "Aarav Sharma", "Grade 8");
        List<FeeItem> grade8Fees = List.of(
                new FeeItem("Tuition Fee", new BigDecimal("25000.00")),
                new FeeItem("Transport Fee", new BigDecimal("6000.00")),
                new FeeItem("Library Fee", new BigDecimal("1500.00"))
        );
        Invoice inv = new Invoice("INV-2026-001", s1, grade8Fees);
        invoices.put(inv.invoiceId, inv);

        System.out.println("=== Flow 1: Invoice Generated ===");
        System.out.println("Invoice: " + inv.invoiceId + " | Student: " + s1.name() + " (" + s1.grade() + ")");
        inv.items.forEach(item -> System.out.printf("  - %-15s : %s%n", item.head(), item.amount()));
        System.out.println("Total Payable: " + inv.totalAmount + " | Status: " + inv.getStatus());

        // Flow 2: Payment Processing & Receipt Generation
        System.out.println("\n=== Flow 2: Payment & Receipt ===");
        BigDecimal payment = new BigDecimal("20000.00");
        inv.applyPayment(payment);
        System.out.println("Receipt #RCP-9001 | Date: " + LocalDateTime.now().withNano(0));
        System.out.println("  Paid: " + payment + " | Remaining Balance: " + inv.getBalance()
                + " | Status: " + inv.getStatus());
    }
}

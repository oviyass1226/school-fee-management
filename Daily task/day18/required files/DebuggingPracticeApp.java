import java.util.List;
import java.util.Map;

/**
 * Day 18 - IDE & Debugging + AI Stack Trace Interpretation:
 * Demonstrates capturing stack traces from common runtime bugs
 * (NullPointerException and ArithmeticException) and verifying the fixed versions.
 */
public class DebuggingPracticeApp {

    public static void main(String[] args) {
        Map<String, String> studentEmails = Map.of("S101", "aarav@school.edu");

        System.out.println("=== 1. Stack Trace #1: NullPointerException ===");
        try {
            printUpperEmailBuggy(studentEmails, "S999");
        } catch (NullPointerException ex) {
            ex.printStackTrace(System.out);
        }
        System.out.println("Fixed lookup S999: " + formatEmailFixed(studentEmails, "S999"));

        System.out.println("\n=== 2. Stack Trace #2: ArithmeticException ===");
        try {
            computeInstallmentBuggy(15000, List.of());
        } catch (ArithmeticException ex) {
            ex.printStackTrace(System.out);
        }
        System.out.println("Fixed installment (0 months): " + computeInstallmentFixed(15000, List.of()));
        System.out.println("Fixed installment (3 months): " + computeInstallmentFixed(15000, List.of("Jan", "Feb", "Mar")));
    }

    private static void printUpperEmailBuggy(Map<String, String> emails, String id) {
        String email = emails.get(id); // returns null for missing key
        System.out.println(email.toUpperCase());
    }

    private static String formatEmailFixed(Map<String, String> emails, String id) {
        String email = emails.get(id);
        return (email == null || email.isBlank()) ? "N/A" : email.toUpperCase();
    }

    private static int computeInstallmentBuggy(int totalFee, List<String> months) {
        return totalFee / months.size(); // throws / by zero when months is empty
    }

    private static int computeInstallmentFixed(int totalFee, List<String> months) {
        if (months == null || months.isEmpty()) {
            return totalFee;
        }
        return totalFee / months.size();
    }
}

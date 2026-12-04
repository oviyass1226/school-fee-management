import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import java.util.Optional;

/**
 * Day 15 - Optional & java.time:
 * Subscription Calculator + Optional lookup refactoring with custom exception.
 */
public class SubscriptionCalculatorApp {

    static class SubscriptionNotFoundException extends RuntimeException {
        SubscriptionNotFoundException(String message) { super(message); }
    }

    record Subscription(String id, String customer, LocalDate startDate, int termDays, int graceDays) {}

    private static final Map<String, Subscription> REPO = Map.of(
            "SUB-101", new Subscription("SUB-101", "Aarav Sharma", LocalDate.now().minusDays(20), 30, 7)
    );

    public static Optional<Subscription> findById(String id) {
        return Optional.ofNullable(id).map(String::trim).map(REPO::get);
    }

    public static void main(String[] args) {
        Subscription sub = findById("SUB-101")
                .orElseThrow(() -> new SubscriptionNotFoundException("Subscription not found: SUB-101"));

        LocalDate today = LocalDate.now();
        LocalDate expiry = sub.startDate().plusDays(sub.termDays());
        LocalDate graceEnd = expiry.plusDays(sub.graceDays());
        long daysRemaining = ChronoUnit.DAYS.between(today, expiry);

        ZonedDateTime istNow = ZonedDateTime.ofInstant(Instant.now(), ZoneId.of("Asia/Kolkata"));
        ZonedDateTime utcNow = istNow.withZoneSameInstant(ZoneId.of("UTC"));

        System.out.println("Subscription : " + sub.id() + " (" + sub.customer() + ")");
        System.out.println("Start Date   : " + sub.startDate());
        System.out.println("Expiry Date  : " + expiry + " (Days remaining: " + daysRemaining + ")");
        System.out.println("Grace Ends   : " + graceEnd);
        System.out.println("IST Time     : " + istNow.toLocalDateTime().withNano(0) + " IST");
        System.out.println("UTC Time     : " + utcNow.toLocalDateTime().withNano(0) + " UTC");

        try {
            findById("SUB-999")
                    .orElseThrow(() -> new SubscriptionNotFoundException("Subscription not found: SUB-999"));
        } catch (SubscriptionNotFoundException ex) {
            System.out.println("Handled orElseThrow: " + ex.getMessage());
        }
    }
}

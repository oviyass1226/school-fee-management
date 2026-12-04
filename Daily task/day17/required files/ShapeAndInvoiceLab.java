import java.util.List;

/**
 * Day 17 - Java 9-21 Features:
 * Sealed Shape hierarchy + exhaustive pattern-matching switch,
 * text-block invoice email, List.of immutability, and String.strip/isBlank.
 */
public class ShapeAndInvoiceLab {

    sealed interface Shape permits Circle, Rectangle, Triangle {}
    record Circle(double radius) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
    record Triangle(double base, double height) implements Shape {}

    public static double area(Shape shape) {
        return switch (shape) {
            case Circle c -> Math.PI * c.radius() * c.radius();
            case Rectangle r -> r.width() * r.height();
            case Triangle t -> 0.5 * t.base() * t.height();
        };
    }

    public static void main(String[] args) {
        List<Shape> shapes = List.of(new Circle(3.0), new Rectangle(4.0, 5.0), new Triangle(6.0, 4.0));
        System.out.println("=== 1. Sealed Shapes & Pattern-Matching Switch ===");
        shapes.forEach(s -> System.out.printf("  %s -> area = %.2f%n", s, area(s)));

        System.out.println("\n=== 2. Immutable List.of UnsupportedOperationException ===");
        try {
            shapes.add(new Circle(1.0));
        } catch (UnsupportedOperationException ex) {
            System.out.println("  Caught UnsupportedOperationException on List.of().add(...)");
        }

        System.out.println("\n=== 3. String strip() & isBlank() ===");
        String rawName = "   Aarav Sharma   ";
        String blankInput = "   \t  ";
        System.out.println("  Cleaned name : '" + rawName.strip() + "'");
        System.out.println("  isBlank()    : " + blankInput.isBlank());

        String email = """
                === 4. Invoice Email (Text Block) ===
                Subject: Fee Invoice #INV-2026-01
                Dear %s,
                Your term fee of INR %.2f is due on 2026-12-15.
                Regards, Accounts Office
                """.formatted(rawName.strip(), 25000.00);
        System.out.println("\n" + email);
    }
}

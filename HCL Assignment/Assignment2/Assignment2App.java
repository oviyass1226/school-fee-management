import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Assignment 2 (Modern Java 8-21):
 * 1. Stream pipeline for passed count, highest mark, and average mark.
 * 2. Optional to safely handle student lookups that may return no result.
 * 3. Text-block based report and switch expression to map marks to grades.
 */
public class Assignment2App {

    private static final int PASS_MARK = 50;

    /**
     * Represents a student with an ID, full name, and marks (0-100).
     */
    public record Student(String id, String name, int marks) {
        public Student {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("Student ID must not be blank.");
            }
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Student name must not be blank.");
            }
            if (marks < 0 || marks > 100) {
                throw new IllegalArgumentException("Marks must be between 0 and 100.");
            }
        }
    }

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student("S101", "Aarav Sharma", 88),
                new Student("S102", "Diya Nair", 45),
                new Student("S103", "Karthik Verma", 72),
                new Student("S104", "Meera Iyer", 95),
                new Student("S105", "Rohan Das", 38),
                new Student("S106", "Ananya Rao", 50),
                new Student("S107", "Vikram Patel", 64),
                new Student("S108", "Sneha Kulkarni", 49),
                new Student("S109", "Nikhil Joshi", 81),
                new Student("S110", "Pooja Menon", 57),
                new Student("S111", "Siddharth Gupta", 91),
                new Student("S112", "Kavya Reddy", 33)
        );

        // 1. Stream pipelines for summary metrics
        long passedCount = students.stream()
                .filter(student -> student.marks() >= PASS_MARK)
                .count();

        int highestMark = students.stream()
                .mapToInt(Student::marks)
                .max()
                .orElse(0);

        double averageMark = students.stream()
                .mapToInt(Student::marks)
                .average()
                .orElse(0.0);

        // 2. Optional-based safe searches (existing ID and missing ID)
        String foundSummary = formatSearchResult("S104", findStudentById(students, "S104"));
        String missingSummary = formatSearchResult("S999", findStudentById(students, "S999"));

        // 3. Switch-expression grade mapping + Stream table rows + Text-block report
        String gradeRows = students.stream()
                .map(student -> String.format(
                        "| %-5s | %-16s | %5d | %-5s | %-6s |",
                        student.id(),
                        student.name(),
                        student.marks(),
                        mapMarkToGrade(student.marks()),
                        student.marks() >= PASS_MARK ? "PASS" : "FAIL"
                ))
                .collect(Collectors.joining(System.lineSeparator()));

        String report = """
                ===========================================================
                           STUDENT PERFORMANCE REPORT (JAVA 8-21)
                ===========================================================
                Total Students   : %d
                Passed (>= 50)   : %d
                Highest Mark     : %d
                Average Mark     : %.2f
                -----------------------------------------------------------
                | ID    | Name             | Marks | Grade | Status |
                |-------|------------------|-------|-------|--------|
                %s
                -----------------------------------------------------------
                Safe Student Search (Optional):
                  - %s
                  - %s
                ===========================================================
                """.formatted(
                students.size(),
                passedCount,
                highestMark,
                averageMark,
                gradeRows,
                foundSummary,
                missingSummary
        );

        System.out.print(report);
    }

    /**
     * Searches for a student by ID using Streams and returns an Optional.
     */
    public static Optional<Student> findStudentById(List<Student> students, String studentId) {
        if (studentId == null || studentId.isBlank()) {
            return Optional.empty();
        }
        return students.stream()
                .filter(student -> student.id().equalsIgnoreCase(studentId))
                .findFirst();
    }

    /**
     * Safely formats an Optional<Student> lookup without throwing if absent.
     */
    public static String formatSearchResult(String queryId, Optional<Student> result) {
        return result
                .map(student -> "Search [%s] -> Found: %s (%s), Marks: %d, Grade: %s"
                        .formatted(queryId, student.name(), student.id(), student.marks(),
                                mapMarkToGrade(student.marks())))
                .orElse("Search [%s] -> No student found for ID '%s'.".formatted(queryId, queryId));
    }

    /**
     * Maps numerical marks (0-100) to letter grades using a switch expression.
     */
    public static String mapMarkToGrade(int marks) {
        return switch (marks / 10) {
            case 10, 9 -> "A+";
            case 8 -> "A";
            case 7 -> "B";
            case 6 -> "C";
            case 5 -> "D";
            default -> "F";
        };
    }
}

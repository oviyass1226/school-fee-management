import java.util.List;
import java.util.Optional;

/**
 * Assignment 3 - Student Record Application used to demonstrate
 * Git branching, merging, merge-conflict resolution, .gitignore,
 * and remote push/pull workflows.
 */
public class StudentRecordApp {

    public record Student(String id, String name, int marks) {}

    public static Optional<Student> findById(List<Student> students, String id) {
        if (id == null || id.isBlank()) {
            return Optional.empty();
        }
        return students.stream()
                .filter(student -> student.id().equalsIgnoreCase(id))
                .findFirst();
    }

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student("S101", "Aarav Sharma", 88),
                new Student("S102", "Diya Nair", 45),
                new Student("S103", "Karthik Verma", 72),
                new Student("S104", "Meera Iyer", 95)
        );

        System.out.println("=== HCL Student Record System (2026) [Pass >= 50] ===");
        students.forEach(student -> System.out.println(
                student.id() + " - " + student.name()
                        + " (" + student.marks() + ", "
                        + (student.marks() >= 50 ? "PASS" : "FAIL") + ")"
        ));
        System.out.println("Lookup S102: "
                + findById(students, "S102").map(Student::name).orElse("Not Found"));
    }
}

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Day 11 - Reviewed & Fixed StudentService (5+ AI-generated issues resolved).
 */
public class StudentService {

    private final Map<String, Student> store = new LinkedHashMap<>();

    public void register(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student must not be null.");
        }
        if (store.containsKey(student.getId())) {
            throw new IllegalArgumentException("Duplicate student ID: " + student.getId());
        }
        store.put(student.getId(), student);
    }

    public Optional<Student> findById(String id) {
        if (id == null || id.isBlank()) {
            return Optional.empty();
        }
        return Optional.ofNullable(store.get(id.trim()));
    }

    public Collection<Student> getAll() {
        return Collections.unmodifiableCollection(store.values());
    }

    public static void main(String[] args) {
        StudentService service = new StudentService();
        service.register(new Student("S101", "Aarav Sharma", "10-A", 8.9));
        service.register(new Student("S102", "Diya Nair", "10-B", 9.4));

        System.out.println("Registered students: " + service.getAll());
        System.out.println("Find S101: " + service.findById("S101").map(Student::getName).orElse("Not Found"));
        System.out.println("Find S999: " + service.findById("S999").map(Student::getName).orElse("Not Found"));
    }
}

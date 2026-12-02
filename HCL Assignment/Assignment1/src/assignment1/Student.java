package assignment1;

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


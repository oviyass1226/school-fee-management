import java.util.Objects;

/**
 * Day 11 - Student POJO (refined via specific prompt):
 * Immutable-friendly fields, constructor validation, getters, equals/hashCode, toString.
 */
public class Student {
    private final String id;
    private final String name;
    private final String grade;
    private double gpa;

    public Student(String id, String name, String grade, double gpa) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID must not be blank.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name must not be blank.");
        if (grade == null || grade.isBlank()) throw new IllegalArgumentException("Grade must not be blank.");
        if (gpa < 0.0 || gpa > 10.0) throw new IllegalArgumentException("GPA must be between 0.0 and 10.0.");
        this.id = id.trim();
        this.name = name.trim();
        this.grade = grade.trim();
        this.gpa = gpa;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getGrade() { return grade; }
    public double getGpa() { return gpa; }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 10.0) throw new IllegalArgumentException("GPA must be between 0.0 and 10.0.");
        this.gpa = gpa;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Student s && Objects.equals(id, s.id));
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return String.format("Student[id=%s, name=%s, grade=%s, gpa=%.2f]", id, name, grade, gpa);
    }
}

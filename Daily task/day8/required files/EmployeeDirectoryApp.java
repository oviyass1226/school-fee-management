import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * Day 8 - Collections Framework (Maps, Comparable, Comparator, equals/hashCode):
 * Employee Directory demonstrating HashMap lookup, merge() frequency count,
 * TreeMap department report, Comparable by id, top-5 salary Comparator chain,
 * and missing-hashCode bug demo + fix.
 */
public class EmployeeDirectoryApp {

    public static final class Employee implements Comparable<Employee> {
        private final String id;
        private final String name;
        private final String department;
        private final double salary;

        public Employee(String id, String name, String department, double salary) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public String getDepartment() { return department; }
        public double getSalary() { return salary; }

        @Override
        public int compareTo(Employee other) {
            return this.id.compareTo(other.id);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Employee other)) return false;
            return Objects.equals(id, other.id);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }

        @Override
        public String toString() {
            return String.format("%s | %-15s | %-11s | %.2f", id, name, department, salary);
        }
    }

    static final class BrokenKey {
        private final String code;
        BrokenKey(String code) { this.code = code; }

        @Override
        public boolean equals(Object o) {
            return o instanceof BrokenKey other && Objects.equals(code, other.code);
        }
        // Missing hashCode() intentionally!
    }

    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>(List.of(
                new Employee("E105", "Rohan Das", "Engineering", 92000),
                new Employee("E101", "Aarav Sharma", "Engineering", 115000),
                new Employee("E108", "Sneha Kulkarni", "Finance", 78000),
                new Employee("E102", "Diya Nair", "HR", 65000),
                new Employee("E104", "Meera Iyer", "Engineering", 125000),
                new Employee("E107", "Vikram Patel", "Finance", 88000),
                new Employee("E103", "Karthik Verma", "HR", 72000),
                new Employee("E106", "Ananya Rao", "Engineering", 98000)
        ));

        // 1. HashMap lookup
        Map<String, Employee> byId = new HashMap<>();
        list.forEach(e -> byId.put(e.getId(), e));
        System.out.println("1. HashMap lookup E104: " + byId.get("E104"));

        // 2. Frequency count with Map.merge()
        Map<String, Integer> deptCount = new HashMap<>();
        for (Employee e : list) {
            deptCount.merge(e.getDepartment(), 1, Integer::sum);
        }
        System.out.println("2. Department frequency (merge): " + deptCount);

        // 3. TreeMap sorted department report
        Map<String, List<Employee>> deptReport = new TreeMap<>();
        for (Employee e : list) {
            deptReport.computeIfAbsent(e.getDepartment(), k -> new ArrayList<>()).add(e);
        }
        System.out.println("3. TreeMap Department Report:");
        deptReport.forEach((dept, emps) -> System.out.println("   " + dept + " (" + emps.size() + "): "
                + emps.stream().map(Employee::getName).toList()));

        // 4. Comparable by id
        Collections.sort(list);
        System.out.println("4. Sorted by Comparable (id): "
                + list.stream().map(Employee::getId).toList());

        // 5. Top-5 salary Comparator chain
        System.out.println("5. Top-5 Salaries (Comparator chain):");
        list.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed()
                        .thenComparing(Employee::getName))
                .limit(5)
                .forEach(e -> System.out.println("   " + e));

        // 6. Missing hashCode() bug demo & fix
        Map<BrokenKey, String> brokenMap = new HashMap<>();
        brokenMap.put(new BrokenKey("K1"), "Found!");
        System.out.println("\n6. Missing hashCode() bug lookup: " + brokenMap.get(new BrokenKey("K1")));

        Map<Employee, String> fixedMap = new HashMap<>();
        fixedMap.put(new Employee("E101", "Aarav Sharma", "Engineering", 115000), "Found!");
        System.out.println("   Fixed equals+hashCode lookup : "
                + fixedMap.get(new Employee("E101", "Aarav", "Eng", 0)));
    }
}

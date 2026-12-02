package assignment1;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Assignment 1:
 * 1. Store at least ten Student records in a collection.
 * 2. Use Predicate to filter students scoring 50 or above,
 *    Function to convert each student into a display string,
 *    and Consumer to print the result.
 */
public class Assignment1App {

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

        Predicate<Student> hasPassed = student -> student.marks() >= 50;

        Function<Student, String> toDisplayString = student -> String.format(
                "ID: %-5s | Name: %-16s | Marks: %3d | Status: PASS",
                student.id(),
                student.name(),
                student.marks()
        );

        Consumer<String> printLine = System.out::println;

        printLine.accept("=== Assignment 1: Students Scoring 50 or Above ===");
        printLine.accept("Total students in collection: " + students.size());
        printLine.accept("--------------------------------------------------");

        students.stream()
                .filter(hasPassed)
                .map(toDisplayString)
                .forEach(printLine);
    }
}


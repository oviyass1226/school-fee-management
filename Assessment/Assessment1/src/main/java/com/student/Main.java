
package com.student;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.concurrent.CompletableFuture;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        // Adding 10 students
        students.add(new Student(101, "Arun", "CSE", 5, 85, 90, 80));
        students.add(new Student(102, "Priya", "ECE", 5, 92, 88, 95));
        students.add(new Student(103, "Karthik", "IT", 5, 65, 70, 72));
        students.add(new Student(104, "Divya", "CSE", 5, 78, 82, 85));
        students.add(new Student(105, "Rahul", "ECE", 5, 55, 60, 58));
        students.add(new Student(106, "Sneha", "IT", 5, 95, 98, 92));
        students.add(new Student(107, "Vijay", "CSE", 5, 72, 75, 70));
        students.add(new Student(108, "Meena", "ECE", 5, 88, 90, 85));
        students.add(new Student(109, "Ajay", "IT", 5, 80, 85, 82));
        students.add(new Student(110, "Kavya", "CSE", 5, 60, 65, 68));

        // Display all students
        System.out.println("===== ALL STUDENT RECORDS =====");

        for (Student s : students) {

            System.out.println(
                s.getStudentId() + " | " +
                s.getStudentName() + " | " +
                s.getDepartment() + " | " +
                String.format("%.2f", s.getPercentage()) + "%"
            );
        }


// Filter students scoring above 75%

Predicate<Student> highScorers =
        s -> s.getPercentage() > 75;

System.out.println("\n===== STUDENTS ABOVE 75% =====");

students.stream()
        .filter(highScorers)
        .forEach(s -> System.out.println(
                s.getStudentName() + " - " +
                String.format("%.2f", s.getPercentage()) + "%"
        ));


System.out.println("\n===== AVERAGE STUDENT PERCENTAGE =====");

double averagePercentage = students.stream()
        .mapToDouble(s -> s.getPercentage())
        .average()
        .orElse(0.0);

System.out.println("Average Percentage: " +
        String.format("%.2f", averagePercentage) + "%");


System.out.println("\n===== TOPPER =====");

Optional<Student> topper = students.stream()
        .max(Comparator.comparingDouble(Student::getTotalMarks));

topper.ifPresent(s -> {
    System.out.println("Student Name: " + s.getStudentName());
    System.out.println("Department: " + s.getDepartment());
    System.out.println("Total Marks: " + s.getTotalMarks());
    System.out.println("Percentage: " + String.format("%.2f", s.getPercentage()) + "%");
});


System.out.println("\n===== DEPARTMENT-WISE STUDENTS =====");

Map<String, List<Student>> departmentGroups =
        students.stream()
                .collect(Collectors.groupingBy(Student::getDepartment));

departmentGroups.forEach((department, studentList) -> {

    System.out.println("\nDepartment: " + department);

    studentList.forEach(s ->
            System.out.println(s.getStudentName())
    );
});


System.out.println("\n===== STUDENTS SORTED BY TOTAL MARKS =====");

List<Student> sortedStudents = students.stream()
        .sorted(Comparator.comparingDouble(Student::getTotalMarks).reversed())
        .toList();

sortedStudents.forEach(s ->
        System.out.println(
                s.getStudentName() + " - " +
                s.getTotalMarks() + " marks"
        )
);

System.out.println("\n===== TOP 3 STUDENTS =====");

sortedStudents.stream()
        .limit(3)
        .forEach(s -> System.out.println(
                s.getStudentName() + " - " +
                s.getTotalMarks() + " marks - " +
                String.format("%.2f", s.getPercentage()) + "%"
        ));


System.out.println("\n===== SEARCH STUDENT =====");

int searchId = 999;

Optional<Student> searchedStudent = students.stream()
        .filter(s -> s.getStudentId() == searchId)
        .findFirst();

searchedStudent.ifPresentOrElse(
        s -> System.out.println(
                "Student Found: " + s.getStudentName() +
                ", Department: " + s.getDepartment()
        ),
        () -> System.out.println("Student record not found!")
);

System.out.println("\n===== DEPARTMENT PERFORMANCE REPORT =====");

departmentGroups.forEach((department, studentList) -> {

    double average = studentList.stream()
            .mapToDouble(Student::getPercentage)
            .average()
            .orElse(0.0);

    Student departmentTopper = studentList.stream()
            .max(Comparator.comparingDouble(Student::getTotalMarks))
            .orElse(null);

    System.out.println("\nDepartment: " + department);
    System.out.println("Number of Students: " + studentList.size());
   System.out.println("Average Percentage: " +
        String.format("%.2f", average) + "%");

    if (departmentTopper != null) {
        System.out.println("Topper: " + departmentTopper.getStudentName());
       System.out.println("Topper Percentage: " +
        String.format("%.2f", departmentTopper.getPercentage()) + "%");
    }
});

List<Student> immutableStudents = List.copyOf(students);

System.out.println("\n===== IMMUTABLE STUDENT RECORDS =====");
System.out.println("Total Students: " + immutableStudents.size());

System.out.println("\n===== ASYNCHRONOUS REPORT =====");

CompletableFuture<Void> reportFuture =
        CompletableFuture.runAsync(() -> {

    System.out.println("Generating report in background...");

    departmentGroups.forEach((department, studentList) -> {

        double average = studentList.stream()
                .mapToDouble(Student::getPercentage)
                .average()
                .orElse(0.0);

        System.out.println("\nDepartment: " + department);
        System.out.println("Student Count: " + studentList.size());
        System.out.println("Average Percentage: " +
        String.format("%.2f", average) + "%");
    });
});

reportFuture.join();

System.out.println("\nReport generation completed!");

    }
}

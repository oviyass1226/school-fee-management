# HCL Assignment — Functional Programming, Modern Java & Git

## Assignment Questions

### Assignment 1
1. Create a `Student` class or `record` with student ID, name, and marks. Store at least ten students in a collection.
2. Use `Predicate` to filter students who scored 50 or above. Use `Function` to convert each student into a display string and `Consumer` to print the result.

### Assignment 2 — Modern Java (8–21)
1. Build a Stream pipeline to calculate the number of passed students, highest mark, and average mark.
2. Use `Optional` to safely handle a student search that may return no result.
3. Create a text-block based report and use a `switch` expression to map marks to grades.

### Assignment 3 — Git Fundamentals and Collaboration
1. Create a Git repository for a student record application and add a README file.
2. Create a feature branch, implement a small feature, commit the changes, and merge the branch.
3. Create a deliberate merge conflict using two branches and document how you resolved it.
4. Prepare a `.gitignore` suitable for a Java/Maven project.
5. Connect to a remote repository and demonstrate push and pull operations.

### Assignment 4 — Maven, IDE, and Debugging
1. Create a Maven Java project using the standard directory structure.
2. Add one external dependency and explain why the project requires it.
3. Run Maven compile, test, and package phases.
4. Write a program with a logical defect, use breakpoints and variable inspection to identify it, and document the correction.
5. Inspect a supplied or self-created stack trace and identify the exception type, likely source, and next debugging step.

### Assignment 5 — SQL and Database
1. Design `Student`, `Course`, and `Enrollment` tables with primary keys and foreign-key relationships.
2. Insert at least ten student records and five course records.
3. Write `SELECT` queries using `WHERE`, `IN`, `BETWEEN`, and `LIKE`.
4. Write `INNER JOIN` and `LEFT JOIN` queries to display student-course information.
5. Use `GROUP BY`, `HAVING`, `COUNT`, and `AVG` to produce a course-wise report.
6. Demonstrate a transaction using `COMMIT` and `ROLLBACK` in a test database.

### Assignment 6 — Spring Core, Spring Boot, and REST
1. Develop a Spring Boot REST service for managing student records.
2. Separate controller, service, repository, entity, and DTO responsibilities.
3. Implement `GET`, `POST`, `PUT`, `PATCH`, and `DELETE` operations where appropriate.
4. Validate incoming data using Bean Validation and `@Valid`.
5. Implement centralized error handling using `@ControllerAdvice`.
6. Document the API endpoints and request/response formats using OpenAPI.

### Assignment 7 — Spring Security and JWT
1. Draw and explain the login-to-protected-request flow for a token-based application.
2. Configure one public endpoint and at least two protected endpoints.
3. Implement role-based authorization for two roles, such as `ADMIN` and `STUDENT`.
4. Explain token expiry, signature validation, and refresh-token risks.
5. Review a sample security configuration and list at least five possible weaknesses or missing controls.

---

## Folder Structure

```text
HCL Assignment/
├── Assignment1/
│   ├── Student.java
│   ├── Assignment1App.java
│   ├── sample_output.txt
│   └── README.md
├── Assignment2/
│   ├── Assignment2App.java
│   ├── sample_output.txt
│   └── README.md
├── Assignment3/
│   ├── StudentRecordApp.java
│   ├── .gitignore
│   ├── sample_output.txt
│   └── README.md
├── Assignment4/
│   ├── pom.xml
│   ├── .gitignore
│   ├── src/main/java/com/hcl/assignment4/FeeDiscountCalculator.java
│   ├── src/test/java/com/hcl/assignment4/FeeDiscountCalculatorTest.java
│   ├── sample_output.txt
│   └── README.md
├── Assignment5/
│   ├── student_course_db.sql
│   ├── sample_output.txt
│   └── README.md
├── Assignment6/
│   ├── pom.xml
│   ├── .gitignore
│   ├── src/main/java/com/hcl/assignment6/...
│   ├── src/test/java/com/hcl/assignment6/StudentControllerTest.java
│   ├── sample_output.txt
│   └── README.md
├── Assignment7/
│   ├── pom.xml
│   ├── .gitignore
│   ├── src/main/java/com/hcl/assignment7/...
│   ├── src/test/java/com/hcl/assignment7/SecurityIntegrationTest.java
│   ├── sample_output.txt
│   └── README.md
├── Explanation.md
└── README.md
```

## How to Compile and Run

### Assignment 1
```powershell
javac --release 21 -d out/a1 "Assignment1/Student.java" "Assignment1/Assignment1App.java"
java -cp out/a1 Assignment1App
```

### Assignment 2
```powershell
javac --release 21 -d out/a2 "Assignment2/Assignment2App.java"
java -cp out/a2 Assignment2App
```

### Assignment 3
```powershell
javac --release 21 -d out/a3 "Assignment3/StudentRecordApp.java"
java -cp out/a3 StudentRecordApp
```

### Assignment 4
```powershell
mvn -f "Assignment4/pom.xml" clean compile test package
java -jar "Assignment4/target/assignment4-maven-debugging-1.0.0.jar"
```

### Assignment 5
```powershell
mysql -u root -p < "Assignment5/student_course_db.sql"
```

### Assignment 6
```powershell
mvn -f "Assignment6/pom.xml" clean test
mvn -f "Assignment6/pom.xml" spring-boot:run
```

### Assignment 7
```powershell
mvn -f "Assignment7/pom.xml" clean test
mvn -f "Assignment7/pom.xml" spring-boot:run
```

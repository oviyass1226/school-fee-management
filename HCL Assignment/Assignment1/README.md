# Assignment 1 — Functional Interfaces (`Predicate`, `Function`, `Consumer`)

## Question
1. Create a `Student` class or `record` with student ID, name, and marks. Store at least ten students in a collection.
2. Use `Predicate` to filter students who scored 50 or above. Use `Function` to convert each student into a display string and `Consumer` to print the result.

## Files
- `Student.java` — immutable `Student(String id, String name, int marks)` record with validation.
- `Assignment1App.java` — stores 12 students and applies `Predicate`, `Function`, and `Consumer` in a stream pipeline.
- `sample_output.txt` — captured console output.

## Compile and Run
From inside `Assignment1/`:
```powershell
javac --release 21 -d out Student.java Assignment1App.java
java -cp out Assignment1App
```

## Sample Output
```text
=== Assignment 1: Students Scoring 50 or Above ===
Total students in collection: 12
--------------------------------------------------
ID: S101  | Name: Aarav Sharma     | Marks:  88 | Status: PASS
ID: S103  | Name: Karthik Verma    | Marks:  72 | Status: PASS
ID: S104  | Name: Meera Iyer       | Marks:  95 | Status: PASS
ID: S106  | Name: Ananya Rao       | Marks:  50 | Status: PASS
ID: S107  | Name: Vikram Patel     | Marks:  64 | Status: PASS
ID: S109  | Name: Nikhil Joshi     | Marks:  81 | Status: PASS
ID: S110  | Name: Pooja Menon      | Marks:  57 | Status: PASS
ID: S111  | Name: Siddharth Gupta  | Marks:  91 | Status: PASS
```

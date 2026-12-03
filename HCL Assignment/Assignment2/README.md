# Assignment 2 — Modern Java (8–21)

## Question
1. Build a Stream pipeline to calculate the number of passed students, highest mark, and average mark.
2. Use `Optional` to safely handle a student search that may return no result.
3. Create a text-block based report and use a `switch` expression to map marks to grades.

## Files
- `Assignment2App.java` — self-contained program with `Student` record, Stream aggregations, `Optional` search helper, `switch` grade mapping, and text-block report.
- `sample_output.txt` — captured console output.

## Compile and Run
From inside `Assignment2/`:
```powershell
javac --release 21 -d out Assignment2App.java
java -cp out Assignment2App
```

## Sample Output
```text
===========================================================
           STUDENT PERFORMANCE REPORT (JAVA 8-21)
===========================================================
Total Students   : 12
Passed (>= 50)   : 8
Highest Mark     : 95
Average Mark     : 63.58
-----------------------------------------------------------
| ID    | Name             | Marks | Grade | Status |
|-------|------------------|-------|-------|--------|
| S101  | Aarav Sharma     |    88 | A     | PASS   |
| S102  | Diya Nair        |    45 | F     | FAIL   |
| S103  | Karthik Verma    |    72 | B     | PASS   |
| S104  | Meera Iyer       |    95 | A+    | PASS   |
| S105  | Rohan Das        |    38 | F     | FAIL   |
| S106  | Ananya Rao       |    50 | D     | PASS   |
| S107  | Vikram Patel     |    64 | C     | PASS   |
| S108  | Sneha Kulkarni   |    49 | F     | FAIL   |
| S109  | Nikhil Joshi     |    81 | A     | PASS   |
| S110  | Pooja Menon      |    57 | D     | PASS   |
| S111  | Siddharth Gupta  |    91 | A+    | PASS   |
| S112  | Kavya Reddy      |    33 | F     | FAIL   |
-----------------------------------------------------------
Safe Student Search (Optional):
  - Search [S104] -> Found: Meera Iyer (S104), Marks: 95, Grade: A+
  - Search [S999] -> No student found for ID 'S999'.
===========================================================
```

# Assignment 5 — SQL and Database

## Question
1. Design `Student`, `Course`, and `Enrollment` tables with primary keys and foreign-key relationships.
2. Insert at least ten student records and five course records.
3. Write `SELECT` queries using `WHERE`, `IN`, `BETWEEN`, and `LIKE`.
4. Write `INNER JOIN` and `LEFT JOIN` queries to display student-course information.
5. Use `GROUP BY`, `HAVING`, `COUNT`, and `AVG` to produce a course-wise report.
6. Demonstrate a transaction using `COMMIT` and `ROLLBACK` in a test database.

## Files
- `student_course_db.sql` — MySQL DDL, seed data (10 students, 5 courses, 10 enrollments), filtering queries, joins, course-wise aggregation report, and `COMMIT`/`ROLLBACK` transaction demo.
- `sample_output.txt` — summary of queries and MySQL execution command.

## How to Run
```powershell
mysql -u root -p < "Assignment5/student_course_db.sql"
```

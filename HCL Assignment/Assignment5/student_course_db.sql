-- Assignment 5 — SQL and Database (MySQL 8.0)

CREATE DATABASE IF NOT EXISTS college_db;
USE college_db;

DROP TABLE IF EXISTS Enrollment;
DROP TABLE IF EXISTS Course;
DROP TABLE IF EXISTS Student;

-- 1. Tables with Primary Keys and Foreign-Key Relationships
CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    full_name  VARCHAR(60) NOT NULL,
    email      VARCHAR(80) NOT NULL UNIQUE,
    city       VARCHAR(40) NOT NULL,
    gpa        DECIMAL(3, 2) NOT NULL CHECK (gpa BETWEEN 0.00 AND 10.00)
);

CREATE TABLE Course (
    course_id   INT PRIMARY KEY,
    course_code VARCHAR(15) NOT NULL UNIQUE,
    course_name VARCHAR(80) NOT NULL,
    credits     INT NOT NULL CHECK (credits > 0)
);

CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id    INT NOT NULL,
    course_id     INT NOT NULL,
    enrolled_on   DATE NOT NULL,
    score         DECIMAL(5, 2) NOT NULL CHECK (score BETWEEN 0 AND 100),
    CONSTRAINT fk_enroll_student FOREIGN KEY (student_id) REFERENCES Student(student_id),
    CONSTRAINT fk_enroll_course  FOREIGN KEY (course_id)  REFERENCES Course(course_id)
);

-- 2. Insert 10 Student Records and 5 Course Records
INSERT INTO Student (student_id, full_name, email, city, gpa) VALUES
(1,  'Aarav Sharma',    'aarav@college.edu',   'Bengaluru', 8.90),
(2,  'Ananya Rao',      'ananya@college.edu',  'Chennai',   9.20),
(3,  'Diya Nair',       'diya@college.edu',    'Kochi',     8.40),
(4,  'Karthik Verma',   'karthik@college.edu', 'Hyderabad', 7.80),
(5,  'Meera Iyer',      'meera@college.edu',   'Chennai',   9.50),
(6,  'Rohan Das',       'rohan@college.edu',   'Kolkata',   7.10),
(7,  'Sneha Patel',     'sneha@college.edu',   'Mumbai',    8.60),
(8,  'Vikram Joshi',    'vikram@college.edu',  'Pune',      8.10),
(9,  'Pooja Menon',     'pooja@college.edu',   'Bengaluru', 7.95),
(10, 'Nikhil Gupta',    'nikhil@college.edu',  'Delhi',     6.85);

INSERT INTO Course (course_id, course_code, course_name, credits) VALUES
(101, 'CS201', 'Core Java Programming',   4),
(102, 'CS202', 'Database Systems (SQL)',  4),
(103, 'CS203', 'Data Structures',         4),
(104, 'CS204', 'Spring Boot Basics',      3),
(105, 'CS205', 'Cloud Fundamentals',      3);

INSERT INTO Enrollment (enrollment_id, student_id, course_id, enrolled_on, score) VALUES
(1001, 1, 101, '2026-08-01', 88.50),
(1002, 1, 102, '2026-08-02', 91.00),
(1003, 2, 101, '2026-08-01', 94.00),
(1004, 2, 103, '2026-08-03', 89.00),
(1005, 3, 102, '2026-08-02', 84.00),
(1006, 4, 101, '2026-08-04', 76.50),
(1007, 5, 102, '2026-08-02', 96.00),
(1008, 6, 103, '2026-08-05', 71.00),
(1009, 7, 104, '2026-08-06', 85.00),
(1010, 8, 104, '2026-08-06', 79.00);
-- Note: Students 9 & 10 and Course 105 have no enrollments to demonstrate LEFT JOIN.

-- 3. SELECT Queries using WHERE, IN, BETWEEN, and LIKE
SELECT student_id, full_name, city, gpa FROM Student WHERE city = 'Chennai';
SELECT student_id, full_name, city FROM Student WHERE city IN ('Bengaluru', 'Chennai', 'Mumbai');
SELECT student_id, full_name, gpa FROM Student WHERE gpa BETWEEN 8.00 AND 9.50 ORDER BY gpa DESC;
SELECT student_id, full_name, email FROM Student WHERE full_name LIKE 'A%';

-- 4. INNER JOIN and LEFT JOIN Queries
SELECT s.student_id, s.full_name, c.course_code, c.course_name, e.score
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
INNER JOIN Course c     ON e.course_id = c.course_id
ORDER BY s.student_id, c.course_code;

SELECT s.student_id, s.full_name, c.course_name, e.score
FROM Student s
LEFT JOIN Enrollment e ON s.student_id = e.student_id
LEFT JOIN Course c     ON e.course_id = c.course_id
ORDER BY s.student_id;

-- 5. Course-wise Report using GROUP BY, HAVING, COUNT, and AVG
SELECT c.course_code,
       c.course_name,
       COUNT(e.enrollment_id) AS enrolled_students,
       ROUND(AVG(e.score), 2) AS avg_score
FROM Course c
JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_code, c.course_name
HAVING COUNT(e.enrollment_id) >= 2 AND AVG(e.score) >= 80.00
ORDER BY avg_score DESC;

-- 6. Transaction Demonstration (COMMIT and ROLLBACK)
START TRANSACTION;
INSERT INTO Enrollment (enrollment_id, student_id, course_id, enrolled_on, score)
VALUES (1011, 9, 105, '2026-08-10', 83.00);
COMMIT;

START TRANSACTION;
UPDATE Student SET gpa = 5.00 WHERE student_id = 1;
ROLLBACK; -- Reverts accidental GPA change; student_id = 1 remains 8.90

SELECT student_id, full_name, gpa FROM Student WHERE student_id = 1;
SELECT * FROM Enrollment WHERE enrollment_id = 1011;

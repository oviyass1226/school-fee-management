
USE CourseEnrollmentDB;

-- Task 3: Retrieve students belonging to CSE department

SELECT *
FROM Student
WHERE department = 'CSE';



-- Task 4: Display courses with fees between 5000 and 20000

SELECT *
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;



-- Task 5: Retrieve students enrolled in multiple courses

SELECT
    s.student_id,
    s.student_name,
    e.course_id,
    e.enrollment_id
FROM Student s
INNER JOIN Enrollment e
ON s.student_id = e.student_id
ORDER BY s.student_id;



-- Task 6: Display all students including those who have not enrolled

SELECT
    s.student_id,
    s.student_name,
    s.department,
    e.enrollment_id,
    e.course_id
FROM Student s
LEFT JOIN Enrollment e
ON s.student_id = e.student_id
ORDER BY s.student_id;



-- Task 7: Course-wise enrollment report

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY c.course_id;



-- Task 8: Display courses having more than 3 enrollments

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
INNER JOIN Enrollment e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;



-- Task 9: Calculate total revenue from successful payments

SELECT
    SUM(amount) AS total_revenue
FROM Payment
WHERE payment_status = 'SUCCESS';



-- Task 10: Create a VIEW for student course and payment details

CREATE VIEW StudentCourseView AS
SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e
ON s.student_id = e.student_id
INNER JOIN Course c
ON e.course_id = c.course_id
INNER JOIN Payment p
ON e.enrollment_id = p.enrollment_id;



-- Task 11: Create an INDEX to improve student enrollment search

CREATE INDEX idx_student_enrollment
ON Enrollment(student_id);



-- Task 12A: Demonstrate COMMIT

START TRANSACTION;

UPDATE Payment
SET amount = 11000
WHERE payment_id = 401;

-- Check the updated amount
SELECT * FROM Payment
WHERE payment_id = 401;

-- Save the change permanently
COMMIT;

-- Verify the committed change
SELECT * FROM Payment
WHERE payment_id = 401;



-- Task 12B: Demonstrate ROLLBACK

START TRANSACTION;

UPDATE Payment
SET amount = 15000
WHERE payment_id = 401;

-- Check the temporary update
SELECT * FROM Payment
WHERE payment_id = 401;

-- Cancel the update
ROLLBACK;

-- Verify the original committed value
SELECT * FROM Payment
WHERE payment_id = 401;


-- Task 13: Identify students whose payment is not completed

SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_id,
    p.amount,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
INNER JOIN Payment p
    ON e.enrollment_id = p.enrollment_id
WHERE p.payment_status IN ('PENDING', 'FAILED')
ORDER BY s.student_id;

USE CourseEnrollmentDB;

-- 1. Insert 10 Student Records
INSERT INTO Student
(student_id, student_name, department, email, admission_date)
VALUES
(101, 'Arun', 'CSE', 'arun@gmail.com', '2025-06-10'),
(102, 'Priya', 'ECE', 'priya@gmail.com', '2025-06-12'),
(103, 'Karthik', 'IT', 'karthik@gmail.com', '2025-06-15'),
(104, 'Divya', 'CSE', 'divya@gmail.com', '2025-06-18'),
(105, 'Rahul', 'ECE', 'rahul@gmail.com', '2025-06-20'),
(106, 'Sneha', 'IT', 'sneha@gmail.com', '2025-06-22'),
(107, 'Vijay', 'CSE', 'vijay@gmail.com', '2025-06-25'),
(108, 'Meena', 'ECE', 'meena@gmail.com', '2025-06-27'),
(109, 'Ajay', 'IT', 'ajay@gmail.com', '2025-07-01'),
(110, 'Kavya', 'CSE', 'kavya@gmail.com', '2025-07-03');

-- Verify student records
SELECT * FROM Student;



-- 2. Insert 5 Course Records
INSERT INTO Course
(course_id, course_name, category, course_fee)
VALUES
(201, 'Java Programming', 'Programming', 10000.00),
(202, 'Python Programming', 'Programming', 8000.00),
(203, 'Database Management', 'Database', 12000.00),
(204, 'Web Development', 'Development', 15000.00),
(205, 'Data Analytics', 'Analytics', 20000.00);

-- Verify course records
SELECT * FROM Course;



-- 3. Insert 15 Enrollment Records
INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, status)
VALUES
(301, 101, 201, '2025-07-10', 'ENROLLED'),
(302, 101, 202, '2025-07-11', 'ENROLLED'),
(303, 102, 201, '2025-07-12', 'COMPLETED'),
(304, 102, 203, '2025-07-13', 'ENROLLED'),
(305, 103, 202, '2025-07-14', 'ENROLLED'),
(306, 103, 204, '2025-07-15', 'COMPLETED'),
(307, 104, 201, '2025-07-16', 'ENROLLED'),
(308, 104, 205, '2025-07-17', 'ENROLLED'),
(309, 105, 203, '2025-07-18', 'ENROLLED'),
(310, 105, 204, '2025-07-19', 'COMPLETED'),
(311, 106, 202, '2025-07-20', 'ENROLLED'),
(312, 107, 201, '2025-07-21', 'ENROLLED'),
(313, 108, 205, '2025-07-22', 'ENROLLED'),
(314, 109, 203, '2025-07-23', 'ENROLLED'),
(315, 110, 204, '2025-07-24', 'ENROLLED');

-- Verify enrollment records
SELECT * FROM Enrollment;



-- 4. Insert Payment Records
INSERT INTO Payment
(payment_id, enrollment_id, amount, payment_date, payment_status)
VALUES
(401, 301, 10000.00, '2025-07-11', 'SUCCESS'),
(402, 302, 8000.00, '2025-07-12', 'SUCCESS'),
(403, 303, 10000.00, '2025-07-13', 'SUCCESS'),
(404, 304, 5000.00, '2025-07-14', 'PENDING'),
(405, 305, 8000.00, '2025-07-15', 'SUCCESS'),
(406, 306, 15000.00, '2025-07-16', 'SUCCESS'),
(407, 307, 5000.00, '2025-07-17', 'PENDING'),
(408, 308, 20000.00, '2025-07-18', 'SUCCESS'),
(409, 309, 6000.00, '2025-07-19', 'SUCCESS'),
(410, 310, 15000.00, '2025-07-20', 'SUCCESS'),
(411, 311, 3000.00, '2025-07-21', 'FAILED'),
(412, 312, 10000.00, '2025-07-22', 'SUCCESS'),
(413, 313, 10000.00, '2025-07-23', 'PENDING'),
(414, 314, 12000.00, '2025-07-24', 'SUCCESS'),
(415, 315, 7500.00, '2025-07-25', 'FAILED');

-- Verify payment records
SELECT * FROM Payment;


-- Online Course Enrollment and Analytics Management System

-- 1. Create Database
CREATE DATABASE CourseEnrollmentDB;

-- 2. Select Database
USE CourseEnrollmentDB;

-- 3. Create Student Table
CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    admission_date DATE NOT NULL
);

-- 4. Create Course Table
CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,
    CHECK (course_fee >= 0)
);

-- 5. Create Enrollment Table
CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,

    FOREIGN KEY (student_id) REFERENCES Student(student_id),
    FOREIGN KEY (course_id) REFERENCES Course(course_id),

    CHECK (status IN ('ENROLLED', 'COMPLETED', 'CANCELLED'))
);

-- 6. Create Payment Table
CREATE TABLE Payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE,
    payment_status VARCHAR(20) NOT NULL,

    FOREIGN KEY (enrollment_id) REFERENCES Enrollment(enrollment_id),

    CHECK (amount >= 0),
    CHECK (payment_status IN ('SUCCESS', 'PENDING', 'FAILED'))
);

-- 7. Verify Tables
SHOW TABLES;

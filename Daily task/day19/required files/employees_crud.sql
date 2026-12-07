-- Day 19: CRUD Operations, Filtering/Sorting & Safe Transactions (MySQL 8.0)

CREATE DATABASE IF NOT EXISTS company_hr;
USE company_hr;

DROP TABLE IF EXISTS employees;
DROP TABLE IF EXISTS departments;

CREATE TABLE departments (
    dept_id   INT PRIMARY KEY,
    dept_name VARCHAR(50) NOT NULL UNIQUE,
    location  VARCHAR(50) NOT NULL
);

CREATE TABLE employees (
    emp_id     INT PRIMARY KEY,
    first_name VARCHAR(40) NOT NULL,
    last_name  VARCHAR(40) NOT NULL,
    email      VARCHAR(80) NOT NULL UNIQUE,
    dept_id    INT NOT NULL,
    job_title  VARCHAR(60) NOT NULL,
    salary     DECIMAL(10, 2) NOT NULL CHECK (salary > 0),
    hire_date  DATE NOT NULL,
    is_active  BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_emp_dept FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
);

-- 5 Departments
INSERT INTO departments (dept_id, dept_name, location) VALUES
(1, 'Engineering', 'Bengaluru'),
(2, 'Human Resources', 'Chennai'),
(3, 'Finance', 'Mumbai'),
(4, 'Marketing', 'Delhi'),
(5, 'Operations', 'Hyderabad');

-- 30 Employees
INSERT INTO employees (emp_id, first_name, last_name, email, dept_id, job_title, salary, hire_date, is_active) VALUES
(1,  'Aarav',     'Sharma',   'aarav.sharma@company.com',   1, 'Senior Software Engineer', 95000.00, '2022-03-15', TRUE),
(2,  'Ananya',    'Rao',      'ananya.rao@company.com',     1, 'Backend Engineer',         78000.00, '2023-06-01', TRUE),
(3,  'Arjun',     'Mehta',    'arjun.mehta@company.com',    3, 'Financial Analyst',        64000.00, '2023-01-20', TRUE),
(4,  'Aditi',     'Verma',    'aditi.verma@company.com',    2, 'HR Specialist',            52000.00, '2024-02-10', TRUE),
(5,  'Akash',     'Nair',     'akash.nair@company.com',     1, 'DevOps Engineer',          88000.00, '2022-11-05', TRUE),
(6,  'Diya',      'Iyer',     'diya.iyer@company.com',      3, 'Senior Accountant',        72000.00, '2021-08-19', TRUE),
(7,  'Karthik',   'Reddy',    'karthik.reddy@company.com',  1, 'Software Engineer',        70000.00, '2024-04-01', TRUE),
(8,  'Meera',     'Kulkarni', 'meera.kulkarni@company.com', 4, 'Marketing Lead',           82000.00, '2022-07-12', TRUE),
(9,  'Rohan',     'Das',      'rohan.das@company.com',      5, 'Operations Coordinator',   48000.00, '2024-05-22', TRUE),
(10, 'Sneha',     'Patel',    'sneha.patel@company.com',    2, 'Talent Acquisition Lead',  68000.00, '2023-03-11', TRUE),
(11, 'Vikram',    'Joshi',    'vikram.joshi@company.com',   1, 'Principal Engineer',      120000.00, '2020-09-01', TRUE),
(12, 'Pooja',     'Menon',    'pooja.menon@company.com',    4, 'Content Strategist',       55000.00, '2023-09-18', TRUE),
(13, 'Nikhil',    'Gupta',    'nikhil.gupta@company.com',   3, 'Finance Manager',          98000.00, '2021-05-10', TRUE),
(14, 'Kavya',     'Singh',    'kavya.singh@company.com',    5, 'Supply Chain Analyst',     61000.00, '2023-10-03', TRUE),
(15, 'Siddharth', 'Bhat',     'siddharth.bhat@company.com', 1, 'QA Engineer',              62000.00, '2024-01-08', TRUE),
(16, 'Aishwarya', 'Nambiar',  'aishwarya.n@company.com',    4, 'Digital Marketer',         59000.00, '2024-06-14', TRUE),
(17, 'Rahul',     'Chopra',   'rahul.chopra@company.com',   5, 'Logistics Manager',        84000.00, '2022-02-28', TRUE),
(18, 'Divya',     'Krishnan', 'divya.k@company.com',        2, 'HR Coordinator',           46000.00, '2024-07-01', FALSE),
(19, 'Varun',     'Malhotra', 'varun.m@company.com',        1, 'Cloud Engineer',           91000.00, '2022-12-12', TRUE),
(20, 'Neha',      'Kapoor',   'neha.kapoor@company.com',    3, 'Audit Associate',          54000.00, '2023-11-25', TRUE),
(21, 'Pranav',    'Desai',    'pranav.desai@company.com',   5, 'Operations Analyst',       57000.00, '2023-04-17', TRUE),
(22, 'Ishita',    'Bose',     'ishita.bose@company.com',    4, 'Brand Manager',            76000.00, '2022-08-09', TRUE),
(23, 'Suresh',    'Pillai',   'suresh.pillai@company.com',  5, 'Warehouse Supervisor',     45000.00, '2021-10-30', FALSE),
(24, 'Tanvi',     'agarwal',  'tanvi.agarwal@company.com',  1, 'Frontend Engineer',        74000.00, '2023-07-21', TRUE),
(25, 'Manish',    'Tiwari',   'manish.tiwari@company.com',  3, 'Tax Consultant',           67000.00, '2022-04-11', TRUE),
(26, 'Ritu',      'Saxena',   'ritu.saxena@company.com',    2, 'Payroll Specialist',       58000.00, '2023-02-14', TRUE),
(27, 'Deepak',    'Chauhan',  'deepak.c@company.com',       1, 'Data Engineer',            89000.00, '2022-06-27', TRUE),
(28, 'Shreya',    'Ghosh',    'shreya.ghosh@company.com',   4, 'SEO Analyst',              51000.00, '2024-03-19', TRUE),
(29, 'Abhishek',  'Mishra',   'abhishek.m@company.com',     5, 'Procurement Lead',         79000.00, '2021-12-06', TRUE),
(30, 'Kiran',     'Shetty',   'kiran.shetty@company.com',   3, 'Junior Analyst',           47000.00, '2024-08-05', TRUE);

-- =========================================================
-- 12 Filtering & Sorting Questions
-- =========================================================

-- Q1: Employees with salary BETWEEN 55,000 and 85,000
SELECT emp_id, first_name, last_name, salary FROM employees
WHERE salary BETWEEN 55000 AND 85000 ORDER BY salary ASC;

-- Q2: Employees whose first_name starts with 'A'
SELECT emp_id, first_name, last_name, dept_id FROM employees
WHERE first_name LIKE 'A%' ORDER BY first_name;

-- Q3: Employees in Engineering (1) or Finance (3)
SELECT emp_id, first_name, dept_id, salary FROM employees
WHERE dept_id IN (1, 3) ORDER BY dept_id, salary DESC;

-- Q4: Employees hired on or after 2024-01-01, newest first
SELECT emp_id, first_name, hire_date FROM employees
WHERE hire_date >= '2024-01-01' ORDER BY hire_date DESC;

-- Q5: Inactive employees OR salary below 50,000
SELECT emp_id, first_name, salary, is_active FROM employees
WHERE is_active = FALSE OR salary < 50000 ORDER BY emp_id;

-- Q6: Top 5 highest-paid employees
SELECT emp_id, first_name, last_name, job_title, salary FROM employees
ORDER BY salary DESC LIMIT 5;

-- Q7: All Engineers sorted by salary descending
SELECT emp_id, first_name, job_title, salary FROM employees
WHERE job_title LIKE '%Engineer%' ORDER BY salary DESC;

-- Q8: Employees hired in 2023
SELECT emp_id, first_name, hire_date FROM employees
WHERE hire_date BETWEEN '2023-01-01' AND '2023-12-31' ORDER BY hire_date;

-- Q9: Distinct job titles sorted alphabetically
SELECT DISTINCT job_title FROM employees ORDER BY job_title ASC;

-- Q10: Employees whose last_name ends with 'a'
SELECT emp_id, first_name, last_name FROM employees
WHERE last_name LIKE '%a' ORDER BY last_name;

-- Q11: Department-wise employee count and average salary
SELECT d.dept_name, COUNT(e.emp_id) AS emp_count, ROUND(AVG(e.salary), 2) AS avg_salary
FROM departments d
JOIN employees e ON d.dept_id = e.dept_id
GROUP BY d.dept_id, d.dept_name
ORDER BY avg_salary DESC;

-- Q12: Active employees NOT in HR (2) or Marketing (4) earning >= 70,000
SELECT emp_id, first_name, dept_id, salary FROM employees
WHERE is_active = TRUE AND dept_id NOT IN (2, 4) AND salary >= 70000
ORDER BY dept_id ASC, salary DESC;

-- =========================================================
-- Safe Updates in a Transaction (with SAVEPOINT & ROLLBACK)
-- =========================================================
START TRANSACTION;

-- 10% raise for Engineering (dept_id = 1)
UPDATE employees SET salary = salary * 1.10 WHERE dept_id = 1;
SAVEPOINT after_eng_raise;

-- Accidental delete
DELETE FROM employees WHERE emp_id = 30;

-- Undo accidental delete while keeping the Engineering raise
ROLLBACK TO SAVEPOINT after_eng_raise;

COMMIT;

SELECT emp_id, first_name, dept_id, salary FROM employees WHERE dept_id = 1 OR emp_id = 30;

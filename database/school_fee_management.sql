
CREATE DATABASE IF NOT EXISTS school_fee_management;

USE school_fee_management;

-- 1. ROLES
CREATE TABLE roles (
    role_id INT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(50) NOT NULL UNIQUE
);

-- 2. USERS
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(150) UNIQUE,
    phone VARCHAR(15),
    role_id INT NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (role_id) REFERENCES roles(role_id)
);

-- 3. CLASSES
CREATE TABLE classes (
    class_id INT AUTO_INCREMENT PRIMARY KEY,
    class_name VARCHAR(50) NOT NULL UNIQUE
);

-- 4. STUDENTS
CREATE TABLE students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    admission_number VARCHAR(50) NOT NULL UNIQUE,
    student_name VARCHAR(150) NOT NULL,
    date_of_birth DATE,
    gender VARCHAR(20),
    class_id INT NOT NULL,
    academic_year VARCHAR(20) NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (class_id) REFERENCES classes(class_id)
);

-- 5. PARENTS
CREATE TABLE parents (
    parent_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL UNIQUE,
    occupation VARCHAR(100),
    address TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- 6. STUDENT PARENTS
CREATE TABLE student_parents (
    student_id INT NOT NULL,
    parent_id INT NOT NULL,
    relationship VARCHAR(30),
    PRIMARY KEY (student_id, parent_id),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (parent_id) REFERENCES parents(parent_id)
);

-- 7. FEE CATEGORIES
CREATE TABLE fee_categories (
    fee_category_id INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255)
);

-- 8. FEE STRUCTURES
CREATE TABLE fee_structures (
    fee_structure_id INT AUTO_INCREMENT PRIMARY KEY,
    class_id INT NOT NULL,
    fee_category_id INT NOT NULL,
    academic_year VARCHAR(20) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    term VARCHAR(30) NOT NULL,
    FOREIGN KEY (class_id) REFERENCES classes(class_id),
    FOREIGN KEY (fee_category_id) REFERENCES fee_categories(fee_category_id),
    UNIQUE (class_id, fee_category_id, academic_year, term),
    CHECK (amount >= 0)
);

-- 9. INVOICES
CREATE TABLE invoices (
    invoice_id INT AUTO_INCREMENT PRIMARY KEY,
    invoice_number VARCHAR(50) NOT NULL UNIQUE,
    student_id INT NOT NULL,
    academic_year VARCHAR(20) NOT NULL,
    term VARCHAR(30) NOT NULL,
    invoice_date DATE NOT NULL,
    due_date DATE,
    total_amount DECIMAL(10,2) NOT NULL,
    concession_amount DECIMAL(10,2) DEFAULT 0,
    final_amount DECIMAL(10,2) NOT NULL,
    paid_amount DECIMAL(10,2) DEFAULT 0,
    status VARCHAR(30) DEFAULT 'UNPAID',
    created_by INT,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (created_by) REFERENCES users(user_id),
    UNIQUE (student_id, academic_year, term),
    CHECK (total_amount >= 0),
    CHECK (concession_amount >= 0),
    CHECK (final_amount >= 0),
    CHECK (paid_amount >= 0),
    CHECK (status IN ('UNPAID', 'PARTIALLY_PAID', 'PAID'))
);

-- 10. INVOICE ITEMS
CREATE TABLE invoice_items (
    invoice_item_id INT AUTO_INCREMENT PRIMARY KEY,
    invoice_id INT NOT NULL,
    fee_category_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (invoice_id) REFERENCES invoices(invoice_id),
    FOREIGN KEY (fee_category_id) REFERENCES fee_categories(fee_category_id),
    CHECK (amount >= 0)
);

-- 11. PAYMENTS
CREATE TABLE payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    invoice_id INT NOT NULL,
    collected_by INT,
    payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    amount DECIMAL(10,2) NOT NULL,
    payment_method VARCHAR(30) NOT NULL,
    transaction_reference VARCHAR(100) UNIQUE,
    payment_status VARCHAR(30) DEFAULT 'SUCCESS',
    FOREIGN KEY (invoice_id) REFERENCES invoices(invoice_id),
    FOREIGN KEY (collected_by) REFERENCES users(user_id),
    CHECK (amount > 0),
    CHECK (payment_method IN ('CASH', 'UPI', 'CARD', 'BANK_TRANSFER'))
);

-- 12. RECEIPTS
CREATE TABLE receipts (
    receipt_id INT AUTO_INCREMENT PRIMARY KEY,
    receipt_number VARCHAR(50) NOT NULL UNIQUE,
    payment_id INT NOT NULL UNIQUE,
    issued_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    receipt_status VARCHAR(20) NOT NULL DEFAULT 'ISSUED',
    FOREIGN KEY (payment_id) REFERENCES payments(payment_id),
    CHECK (receipt_status IN ('ISSUED', 'VOIDED'))
);

-- 13. CONCESSIONS
CREATE TABLE concessions (
    concession_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    approved_by INT,
    concession_type VARCHAR(30) NOT NULL,
    concession_value DECIMAL(10,2) NOT NULL,
    reason VARCHAR(255),
    approval_status VARCHAR(30) DEFAULT 'PENDING',
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (approved_by) REFERENCES users(user_id),
    CHECK (concession_value > 0),
    CHECK (concession_type IN ('PERCENTAGE', 'FIXED')),
    CHECK (approval_status IN ('PENDING', 'APPROVED', 'REJECTED'))
);

-- Performance Indexes
CREATE INDEX idx_students_name ON students(student_name);
CREATE INDEX idx_students_class_year ON students(class_id, academic_year);
CREATE INDEX idx_invoices_student_status ON invoices(student_id, status);
CREATE INDEX idx_payments_invoice_date ON payments(invoice_id, payment_date);
CREATE INDEX idx_concessions_student_status ON concessions(student_id, approval_status);


USE school_fee_management;
SHOW TABLES;

-- INSERT USER ROLES
INSERT INTO roles (role_name) VALUES
('ADMIN'),
('ACCOUNTANT'),
('FEE_COLLECTION_STAFF'),
('PARENT');

-- VERIFY ROLES
SELECT * FROM roles;

-- INSERT CLASSES
INSERT INTO classes (class_name) VALUES
('10-A'),
('10-B'),
('9-A'),
('9-B');

-- INSERT FEE CATEGORIES
INSERT INTO fee_categories (category_name, description) VALUES
('TUITION', 'Regular academic tuition fee'),
('TRANSPORT', 'School transportation fee'),
('EXAM', 'Examination fee'),
('LIBRARY', 'Library usage fee');

-- VERIFY CLASSES
SELECT * FROM classes;

-- VERIFY FEE CATEGORIES
SELECT * FROM fee_categories;

-- INSERT FEE STRUCTURES

INSERT INTO fee_structures
(class_id, fee_category_id, academic_year, amount, term)
VALUES
-- Class 10-A
(1, 1, '2026-2027', 20000, 'TERM 1'),
(1, 2, '2026-2027', 5000, 'TERM 1'),
(1, 3, '2026-2027', 1000, 'TERM 1'),
(1, 4, '2026-2027', 500, 'TERM 1'),

-- Class 10-B
(2, 1, '2026-2027', 20000, 'TERM 1'),
(2, 2, '2026-2027', 5000, 'TERM 1'),
(2, 3, '2026-2027', 1000, 'TERM 1'),
(2, 4, '2026-2027', 500, 'TERM 1'),

-- Class 9-A
(3, 1, '2026-2027', 18000, 'TERM 1'),
(3, 2, '2026-2027', 4500, 'TERM 1'),
(3, 3, '2026-2027', 1000, 'TERM 1'),
(3, 4, '2026-2027', 500, 'TERM 1'),

-- Class 9-B
(4, 1, '2026-2027', 18000, 'TERM 1'),
(4, 2, '2026-2027', 4500, 'TERM 1'),
(4, 3, '2026-2027', 1000, 'TERM 1'),
(4, 4, '2026-2027', 500, 'TERM 1');

-- VERIFY FEE STRUCTURES
SELECT
    c.class_name,
    fc.category_name,
    fs.academic_year,
    fs.term,
    fs.amount
FROM fee_structures fs
JOIN classes c ON fs.class_id = c.class_id
JOIN fee_categories fc ON fs.fee_category_id = fc.fee_category_id
ORDER BY c.class_id, fc.fee_category_id;

-- INSERT SAMPLE STUDENTS

INSERT INTO students
(admission_number, student_name, date_of_birth, gender, class_id, academic_year)
VALUES
('ADM001', 'Anu', '2010-05-12', 'Female', 1, '2026-2027'),
('ADM002', 'Arun', '2010-08-20', 'Male', 1, '2026-2027'),
('ADM003', 'Priya', '2011-02-15', 'Female', 2, '2026-2027'),
('ADM004', 'Karthik', '2011-06-10', 'Male', 3, '2026-2027'),
('ADM005', 'Divya', '2011-09-25', 'Female', 4, '2026-2027');

-- VERIFY STUDENTS

SELECT
    s.student_id,
    s.admission_number,
    s.student_name,
    c.class_name,
    s.academic_year
FROM students s
JOIN classes c ON s.class_id = c.class_id;

-- INSERT PARENT USERS

INSERT INTO users
(username, password, full_name, email, phone, role_id)
VALUES
('parent1', '$2a$10$samplehashedpassword1', 'Ravi Kumar', 'ravi@gmail.com', '9876543210', 4),
('parent2', '$2a$10$samplehashedpassword2', 'Suresh Kumar', 'suresh@gmail.com', '9876543211', 4),
('parent3', '$2a$10$samplehashedpassword3', 'Meena Devi', 'meena@gmail.com', '9876543212', 4);

-- INSERT PARENT DETAILS

INSERT INTO parents (user_id, occupation, address)
VALUES
(1, 'Business', 'Sathyamangalam'),
(2, 'Teacher', 'Erode'),
(3, 'Engineer', 'Coimbatore');

-- LINK PARENTS TO STUDENTS

INSERT INTO student_parents (student_id, parent_id, relationship)
VALUES
(1, 1, 'Father'),
(2, 1, 'Father'),
(3, 2, 'Father'),
(4, 3, 'Mother'),
(5, 3, 'Mother');

-- VERIFY PARENT DETAILS

SELECT
    s.student_name,
    p.parent_id,
    u.full_name AS parent_name,
    sp.relationship
FROM student_parents sp
JOIN students s ON sp.student_id = s.student_id
JOIN parents p ON sp.parent_id = p.parent_id
JOIN users u ON p.user_id = u.user_id;

-- INSERT ADMIN, ACCOUNTANT AND STAFF USERS

INSERT INTO users
(username, password, full_name, email, phone, role_id)
VALUES
('admin', 'TEMP_PASSWORD', 'System Admin',
 'admin@school.com', '9876500001', 1),

('accountant', 'TEMP_PASSWORD', 'School Accountant',
 'accountant@school.com', '9876500002', 2),

('staff1', 'TEMP_PASSWORD', 'Fee Collection Staff',
 'staff1@school.com', '9876500003', 3);

-- VERIFY ALL USERS

SELECT
    u.user_id,
    u.username,
    u.full_name,
    r.role_name
FROM users u
JOIN roles r ON u.role_id = r.role_id;

-- CREATE SAMPLE INVOICE FOR ANU

INSERT INTO invoices (
    invoice_number,
    student_id,
    academic_year,
    term,
    invoice_date,
    due_date,
    total_amount,
    concession_amount,
    final_amount,
    paid_amount,
    status,
    created_by
)
VALUES (
    'INV001',
    (SELECT student_id FROM students WHERE admission_number = 'ADM001'),
    '2026-2027',
    'TERM 1',
    CURDATE(),
    '2027-01-15',
    26500.00,
    0.00,
    26500.00,
    0.00,
    'UNPAID',
    (SELECT user_id FROM users WHERE username = 'admin')
);

-- ADD INVOICE FEE DETAILS

INSERT INTO invoice_items (invoice_id, fee_category_id, amount)
VALUES
(
    (SELECT invoice_id FROM invoices WHERE invoice_number = 'INV001'),
    (SELECT fee_category_id FROM fee_categories WHERE category_name = 'TUITION'),
    20000.00
),
(
    (SELECT invoice_id FROM invoices WHERE invoice_number = 'INV001'),
    (SELECT fee_category_id FROM fee_categories WHERE category_name = 'TRANSPORT'),
    5000.00
),
(
    (SELECT invoice_id FROM invoices WHERE invoice_number = 'INV001'),
    (SELECT fee_category_id FROM fee_categories WHERE category_name = 'EXAM'),
    1000.00
),
(
    (SELECT invoice_id FROM invoices WHERE invoice_number = 'INV001'),
    (SELECT fee_category_id FROM fee_categories WHERE category_name = 'LIBRARY'),
    500.00
);

-- VERIFY INVOICE

SELECT
    i.invoice_number,
    s.student_name,
    i.term,
    fc.category_name,
    ii.amount,
    i.total_amount,
    i.final_amount,
    i.status
FROM invoices i
JOIN students s ON i.student_id = s.student_id
JOIN invoice_items ii ON i.invoice_id = ii.invoice_id
JOIN fee_categories fc ON ii.fee_category_id = fc.fee_category_id
WHERE i.invoice_number = 'INV001';


-- 1. RECORD PAYMENT

INSERT INTO payments (
    invoice_id,
    collected_by,
    amount,
    payment_method,
    payment_status
)
VALUES (
    (SELECT invoice_id FROM invoices WHERE invoice_number = 'INV001'),
    (SELECT user_id FROM users WHERE username = 'staff1'),
    5000.00,
    'CASH',
    'SUCCESS'
);

-- 2. UPDATE INVOICE PAYMENT DETAILS

UPDATE invoices
SET
    paid_amount = (
        SELECT COALESCE(SUM(amount), 0)
        FROM payments
        WHERE invoice_id = invoices.invoice_id
          AND payment_status = 'SUCCESS'
    ),
    status = 'PARTIALLY_PAID'
WHERE invoice_number = 'INV001';

-- 3. GENERATE PAYMENT RECEIPT

INSERT INTO receipts (receipt_number, payment_id)
SELECT
    'REC001',
    payment_id
FROM payments
WHERE invoice_id = (
    SELECT invoice_id
    FROM invoices
    WHERE invoice_number = 'INV001'
)
ORDER BY payment_id DESC
LIMIT 1;

-- 4. VERIFY PAYMENT AND RECEIPT

SELECT
    i.invoice_number,
    s.student_name,
    p.payment_id,
    p.amount AS amount_paid,
    p.payment_method,
    u.full_name AS collected_by,
    r.receipt_number,
    i.total_amount,
    i.paid_amount,
    (i.final_amount - i.paid_amount) AS balance,
    i.status
FROM payments p
JOIN invoices i ON p.invoice_id = i.invoice_id
JOIN students s ON i.student_id = s.student_id
JOIN users u ON p.collected_by = u.user_id
JOIN receipts r ON p.payment_id = r.payment_id
WHERE i.invoice_number = 'INV001';

-- INSERT CONCESSION REQUEST

INSERT INTO concessions (
    student_id,
    approved_by,
    concession_type,
    concession_value,
    reason,
    approval_status
)
VALUES (
    (SELECT student_id FROM students WHERE admission_number = 'ADM001'),
    (SELECT user_id FROM users WHERE username = 'admin'),
    'PERCENTAGE',
    10.00,
    'Academic scholarship',
    'PENDING'
);

-- VERIFY CONCESSION

SELECT
    c.concession_id,
    s.student_name,
    c.concession_type,
    c.concession_value,
    c.reason,
    c.approval_status
FROM concessions c
JOIN students s ON c.student_id = s.student_id;

-- APPROVE CONCESSION

UPDATE concessions
SET approval_status = 'APPROVED'
WHERE student_id = (
    SELECT student_id
    FROM students
    WHERE admission_number = 'ADM001'
)
AND concession_type = 'PERCENTAGE';

-- VERIFY APPROVAL

SELECT
    s.student_name,
    c.concession_type,
    c.concession_value,
    c.approval_status,
    u.full_name AS approved_by
FROM concessions c
JOIN students s ON c.student_id = s.student_id
JOIN users u ON c.approved_by = u.user_id
WHERE s.admission_number = 'ADM001';

-- APPLY APPROVED CONCESSION TO INVOICE

UPDATE invoices i
JOIN concessions c ON i.student_id = c.student_id
SET
    i.concession_amount = i.total_amount * c.concession_value / 100,
    i.final_amount = i.total_amount -
                     (i.total_amount * c.concession_value / 100),
    i.status = CASE
        WHEN i.paid_amount >= (
            i.total_amount -
            (i.total_amount * c.concession_value / 100)
        ) THEN 'PAID'
        ELSE 'PARTIALLY_PAID'
    END
WHERE i.invoice_number = 'INV001'
AND c.approval_status = 'APPROVED'
AND c.concession_type = 'PERCENTAGE';

-- VERIFY UPDATED INVOICE

SELECT
    invoice_number,
    total_amount,
    concession_amount,
    final_amount,
    paid_amount,
    (final_amount - paid_amount) AS balance,
    status
FROM invoices
WHERE invoice_number = 'INV001';

-- DEFAULTER REPORT

SELECT
    s.admission_number,
    s.student_name,
    c.class_name,
    i.invoice_number,
    i.final_amount,
    i.paid_amount,
    (i.final_amount - i.paid_amount) AS pending_amount,
    i.due_date,
    i.status
FROM invoices i
JOIN students s ON i.student_id = s.student_id
JOIN classes c ON s.class_id = c.class_id
WHERE i.final_amount > i.paid_amount
ORDER BY pending_amount DESC;

-- FEE COLLECTION SUMMARY REPORT

SELECT
    COUNT(invoice_id) AS total_invoices,
    SUM(final_amount) AS total_fee_amount,
    SUM(paid_amount) AS total_collected,
    SUM(final_amount - paid_amount) AS total_pending
FROM invoices;

-- PAYMENT METHOD REPORT

SELECT
    payment_method,
    COUNT(payment_id) AS total_transactions,
    SUM(amount) AS total_collected
FROM payments
WHERE payment_status = 'SUCCESS'
GROUP BY payment_method;

-- STAFF COLLECTION REPORT

SELECT
    u.full_name AS staff_name,
    COUNT(p.payment_id) AS total_transactions,
    SUM(p.amount) AS total_collected
FROM payments p
JOIN users u ON p.collected_by = u.user_id
WHERE p.payment_status = 'SUCCESS'
GROUP BY u.user_id, u.full_name;

describe students;
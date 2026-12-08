-- Day 20: Joins, Aggregations, HAVING, Self Join & UNION (E-Commerce Sample DB)

CREATE DATABASE IF NOT EXISTS ecommerce_analytics;
USE ecommerce_analytics;

DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS suppliers;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS customers;
DROP TABLE IF EXISTS staff;

CREATE TABLE categories (
    category_id   INT PRIMARY KEY,
    category_name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE suppliers (
    supplier_id   INT PRIMARY KEY,
    supplier_name VARCHAR(60) NOT NULL,
    city          VARCHAR(40) NOT NULL
);

CREATE TABLE products (
    product_id   INT PRIMARY KEY,
    product_name VARCHAR(80) NOT NULL,
    category_id  INT NOT NULL,
    supplier_id  INT NOT NULL,
    unit_price   DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (category_id) REFERENCES categories(category_id),
    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id)
);

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    full_name   VARCHAR(60) NOT NULL,
    city        VARCHAR(40) NOT NULL
);

CREATE TABLE orders (
    order_id    INT PRIMARY KEY,
    customer_id INT NOT NULL,
    order_date  DATE NOT NULL,
    status      VARCHAR(20) NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE order_items (
    item_id    INT PRIMARY KEY,
    order_id   INT NOT NULL,
    product_id INT NOT NULL,
    quantity   INT NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

CREATE TABLE staff (
    staff_id   INT PRIMARY KEY,
    staff_name VARCHAR(60) NOT NULL,
    role       VARCHAR(40) NOT NULL,
    manager_id INT NULL,
    FOREIGN KEY (manager_id) REFERENCES staff(staff_id)
);

INSERT INTO categories VALUES
(1, 'Electronics'), (2, 'Books'), (3, 'Home');

INSERT INTO suppliers VALUES
(1, 'TechSource India', 'Bengaluru'),
(2, 'BookWorld Distributors', 'Chennai'),
(3, 'HomeCraft Co', 'Mumbai'),
(4, 'Dormant Supplier Ltd', 'Pune');

INSERT INTO products VALUES
(101, 'Mechanical Keyboard', 1, 1, 3500.00),
(102, '27-inch Monitor',     1, 1, 18500.00),
(103, 'Clean Code',          2, 2, 750.00),
(104, 'Effective Java',      2, 2, 950.00),
(105, 'Desk Lamp',           3, 3, 1400.00);

INSERT INTO customers VALUES
(1, 'Aarav Sharma', 'Bengaluru'),
(2, 'Diya Nair',    'Kochi'),
(3, 'Karthik Verma','Hyderabad'),
(4, 'Meera Iyer',   'Chennai');

INSERT INTO orders VALUES
(1001, 1, '2026-11-05', 'COMPLETED'),
(1002, 1, '2026-11-18', 'COMPLETED'),
(1003, 2, '2026-11-22', 'COMPLETED'),
(1004, 3, '2026-12-01', 'PENDING');

INSERT INTO order_items VALUES
(1, 1001, 101, 1),
(2, 1001, 103, 2),
(3, 1002, 102, 1),
(4, 1003, 104, 2),
(5, 1004, 105, 1);

INSERT INTO staff VALUES
(1, 'Vikram Joshi',  'VP Operations', NULL),
(2, 'Ananya Rao',    'Catalog Manager', 1),
(3, 'Rohan Das',     'Fulfillment Lead', 1),
(4, 'Sneha Patel',   'Catalog Analyst', 2);

-- Q1: Customers with no orders (LEFT JOIN + IS NULL)
SELECT c.customer_id, c.full_name, c.city
FROM customers c
LEFT JOIN orders o ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

-- Q2: Revenue per category
SELECT cat.category_name,
       ROUND(SUM(oi.quantity * p.unit_price), 2) AS total_revenue
FROM categories cat
JOIN products p ON cat.category_id = p.category_id
JOIN order_items oi ON p.product_id = oi.product_id
GROUP BY cat.category_id, cat.category_name
ORDER BY total_revenue DESC;

-- Q3: Categories with average order line value > 2000 (HAVING)
SELECT cat.category_name,
       ROUND(AVG(oi.quantity * p.unit_price), 2) AS avg_line_value
FROM categories cat
JOIN products p ON cat.category_id = p.category_id
JOIN order_items oi ON p.product_id = oi.product_id
GROUP BY cat.category_id, cat.category_name
HAVING AVG(oi.quantity * p.unit_price) > 2000;

-- Q4: Employee-manager pairs (SELF JOIN)
SELECT e.staff_name AS employee, e.role, m.staff_name AS manager
FROM staff e
LEFT JOIN staff m ON e.manager_id = m.staff_id
ORDER BY e.staff_id;

-- Q5: Full list of products and suppliers (UNION)
SELECT 'Product' AS entity_type, product_name AS name FROM products
UNION
SELECT 'Supplier' AS entity_type, supplier_name AS name FROM suppliers
ORDER BY entity_type, name;

-- Q6: Top 3 customers by total spend
SELECT c.full_name, ROUND(SUM(oi.quantity * p.unit_price), 2) AS total_spend
FROM customers c
JOIN orders o ON c.customer_id = o.customer_id
JOIN order_items oi ON o.order_id = oi.order_id
JOIN products p ON oi.product_id = p.product_id
GROUP BY c.customer_id, c.full_name
ORDER BY total_spend DESC
LIMIT 3;

-- Q7: Order count and spend per customer (including 0-order customers)
SELECT c.full_name,
       COUNT(DISTINCT o.order_id) AS order_count,
       COALESCE(ROUND(SUM(oi.quantity * p.unit_price), 2), 0.00) AS total_spend
FROM customers c
LEFT JOIN orders o ON c.customer_id = o.customer_id
LEFT JOIN order_items oi ON o.order_id = oi.order_id
LEFT JOIN products p ON oi.product_id = p.product_id
GROUP BY c.customer_id, c.full_name;

-- Q8: Suppliers with no products
SELECT s.supplier_id, s.supplier_name
FROM suppliers s
LEFT JOIN products p ON s.supplier_id = p.supplier_id
WHERE p.product_id IS NULL;

-- Q9: Best-selling products by quantity sold
SELECT p.product_name, SUM(oi.quantity) AS units_sold
FROM products p
JOIN order_items oi ON p.product_id = oi.product_id
GROUP BY p.product_id, p.product_name
ORDER BY units_sold DESC;

-- Q10: Monthly order summary
SELECT DATE_FORMAT(o.order_date, '%Y-%m') AS order_month,
       COUNT(DISTINCT o.order_id) AS total_orders,
       ROUND(SUM(oi.quantity * p.unit_price), 2) AS monthly_revenue
FROM orders o
JOIN order_items oi ON o.order_id = oi.order_id
JOIN products p ON oi.product_id = p.product_id
GROUP BY DATE_FORMAT(o.order_date, '%Y-%m')
ORDER BY order_month;

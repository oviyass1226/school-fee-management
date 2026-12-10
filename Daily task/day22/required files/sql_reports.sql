-- Day 22: 3 SQL Reports Verified Against Known Dataset

-- Report 1: Department-wise total salary (requires GROUP BY)
SELECT d.dept_name, COALESCE(SUM(e.salary), 0) AS total_salary
FROM departments d
LEFT JOIN employees e ON d.dept_id = e.dept_id
GROUP BY d.dept_id, d.dept_name
ORDER BY total_salary DESC;

-- Report 2: Top 3 customers by total spend
SELECT c.full_name, ROUND(SUM(oi.quantity * p.unit_price), 2) AS total_spend
FROM customers c
JOIN orders o ON c.customer_id = o.customer_id
JOIN order_items oi ON o.order_id = oi.order_id
JOIN products p ON oi.product_id = p.product_id
GROUP BY c.customer_id, c.full_name
ORDER BY total_spend DESC
LIMIT 3;

-- Report 3: Customers with zero orders (LEFT JOIN + IS NULL)
SELECT c.customer_id, c.full_name
FROM customers c
LEFT JOIN orders o ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

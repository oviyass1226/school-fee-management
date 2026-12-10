# Day 22 — AI Verification & Error Log

## Errors Found in Initial AI-Generated Drafts & Fixes
1. **Stream Pipeline 2 (`Optional.get()`):** Initial AI snippet called `.max(...).get()`, risking `NoSuchElementException` if all invoices are paid. Fixed with `.orElseThrow(...)`.
2. **SQL Report 1 (`INNER JOIN` vs `LEFT JOIN`):** Initial AI query used `INNER JOIN`, omitting departments with zero employees. Fixed with `LEFT JOIN` + `COALESCE(SUM(...), 0)`.
3. **SQL Report 3 (`NOT IN` with nullable subquery):** Initial AI query used `WHERE customer_id NOT IN (SELECT customer_id FROM orders)` which breaks if `NULL` exists. Fixed with `LEFT JOIN ... WHERE o.order_id IS NULL`.

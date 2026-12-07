# Day 19 — CRUD Operations (MySQL)

## Topic
MySQL CRUD Operations, Filtering/Sorting (`BETWEEN`, `LIKE`, `IN`, `ORDER BY`, `LIMIT`, `GROUP BY`) & Safe Transactions (`START TRANSACTION`, `SAVEPOINT`, `ROLLBACK`, `COMMIT`)

## TOC Sub-topics Covered
- Creating `company_hr` database with `departments` and `employees` tables (foreign key + `CHECK` constraint)
- Inserting 5 departments and 30 employee rows
- Answering 12 filtering and sorting queries
- Practicing safe updates using transactions and savepoints

## Daily Hands-on Task
- Created [`employees_crud.sql`](required%20files/employees_crud.sql) containing schema DDL, 30 employee rows, 12 filtering/sorting queries, and a `START TRANSACTION` / `SAVEPOINT` / `ROLLBACK TO SAVEPOINT` / `COMMIT` workflow.
- Documented execution details in [`output.txt`](output.txt).

## Deliverable
- [`required files/employees_crud.sql`](required%20files/employees_crud.sql)
- [`output.txt`](output.txt)

## Git Commit
`day-19: crud-operations`

## Done When
- `employees_crud.sql` defines `departments` + `employees`, 30 employee rows, 12 filtering/sorting queries, and a safe transaction block

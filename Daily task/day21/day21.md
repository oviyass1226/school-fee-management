# Day 21 — Transactions & Concurrency Control (MySQL)

## Topic
MySQL Transactions (`COMMIT`, `ROLLBACK`, `InnoDB` Row Locking, `SELECT ... FOR UPDATE`)

## Daily Hands-on Task
- Created [`bank_transfer_transactions.sql`](required%20files/bank_transfer_transactions.sql) demonstrating:
  1. **Successful Transfer (`COMMIT`):** Atomically debits `A101` (`2000.00`) and credits `A102`.
  2. **Forced Failure (`ROLLBACK`):** Reverts partial credit when debit fails `CHECK (balance >= 0)`.
  3. **Two-Session Lost Update & Fix:** Shows how concurrent reads without locking overwrite updates, and fixes it using `SELECT ... FOR UPDATE` to acquire an exclusive row lock.
- Documented summary in [`output.txt`](output.txt).

## Deliverable
- [`required files/bank_transfer_transactions.sql`](required%20files/bank_transfer_transactions.sql)
- [`output.txt`](output.txt)

## Git Commit
`day-21: transactions`

## Done When
- Transfer `COMMIT`, forced-failure `ROLLBACK`, and `SELECT ... FOR UPDATE` lost-update fix are documented and committed

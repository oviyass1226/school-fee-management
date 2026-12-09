-- Day 21: MySQL Transactions, COMMIT, ROLLBACK, Lost Update & SELECT ... FOR UPDATE

CREATE DATABASE IF NOT EXISTS bank_tx_lab;
USE bank_tx_lab;

DROP TABLE IF EXISTS accounts;

CREATE TABLE accounts (
    account_no VARCHAR(10) PRIMARY KEY,
    holder     VARCHAR(50) NOT NULL,
    balance    DECIMAL(12, 2) NOT NULL CHECK (balance >= 0)
) ENGINE=InnoDB;

INSERT INTO accounts VALUES
('A101', 'Aarav Sharma', 10000.00),
('A102', 'Diya Nair',     5000.00);

-- =========================================================
-- Part 1: Successful Bank Transfer (COMMIT)
-- =========================================================
START TRANSACTION;
UPDATE accounts SET balance = balance - 2000.00 WHERE account_no = 'A101';
UPDATE accounts SET balance = balance + 2000.00 WHERE account_no = 'A102';
COMMIT;

SELECT * FROM accounts; -- A101: 8000.00, A102: 7000.00

-- =========================================================
-- Part 2: Forced Failure (ROLLBACK)
-- =========================================================
START TRANSACTION;
UPDATE accounts SET balance = balance + 15000.00 WHERE account_no = 'A102';
-- Forced failure: deducting 15000 from A101 (balance 8000) violates CHECK (balance >= 0)
-- UPDATE accounts SET balance = balance - 15000.00 WHERE account_no = 'A101';
ROLLBACK;

SELECT * FROM accounts; -- Unchanged: A101: 8000.00, A102: 7000.00

-- =========================================================
-- Part 3: Lost Update Demo (2 Sessions) & Fix with SELECT ... FOR UPDATE
-- =========================================================
-- [BUGGY - Lost Update without row lock]
-- Session 1: START TRANSACTION; SELECT balance FROM accounts WHERE account_no = 'A101'; -- reads 8000
-- Session 2: START TRANSACTION; SELECT balance FROM accounts WHERE account_no = 'A101'; -- reads 8000
-- Session 1: UPDATE accounts SET balance = 8000 - 1000 WHERE account_no = 'A101'; COMMIT; -- 7000
-- Session 2: UPDATE accounts SET balance = 8000 - 500  WHERE account_no = 'A101'; COMMIT; -- 7500 (Session 1's -1000 is LOST!)

-- [FIXED - Pessimistic Locking with SELECT ... FOR UPDATE]
-- Session 1:
START TRANSACTION;
SELECT balance FROM accounts WHERE account_no = 'A101' FOR UPDATE; -- Acquires X-lock on A101
UPDATE accounts SET balance = balance - 1000.00 WHERE account_no = 'A101';
COMMIT; -- Releases lock; balance is 7000.00

-- Session 2 (blocks on FOR UPDATE until Session 1 commits, then reads 7000.00):
START TRANSACTION;
SELECT balance FROM accounts WHERE account_no = 'A101' FOR UPDATE;
UPDATE accounts SET balance = balance - 500.00 WHERE account_no = 'A101';
COMMIT; -- Final balance is 6500.00 (no lost update!)

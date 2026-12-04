# Day 2 — Language Fundamentals + SSH & GitHub Setup

## Topic
Java Language Fundamentals (Arrays, Constants, Type Casting, Ternary Operator, Overflow Handling, 2-D Arrays) + SSH Key & GitHub Repository Setup

## TOC Sub-topics Covered
- Primitive data types (`int`, `long`, `double`, `char`) and type casting
- Constants (`static final`), arithmetic overflow, and `long` promotion
- Conditional ternary operator (`?:`)
- 1-D arrays (`int[]`) and 2-D arrays (`int[][]`)
- SSH key authentication (`ssh-keygen`, `ssh-agent`) and pushing to GitHub over SSH

## Key Concepts (Session)
- **Constants (`static final`):** Define fixed slab thresholds (`SLAB_LOW_MAX`, `SLAB_MEDIUM_MAX`, `SLAB_HIGH_MAX`) and slab tariff rates cleanly in one place.
- **Type Casting:** Integer division (`total / length`) truncates decimals; casting `(double) total / length` preserves precision, while `(int) exactAverage` demonstrates narrowing conversion.
- **Ternary Operator (`?:`):** Evaluates compact conditional expressions to assign a `char` grade (`'A'`, `'B'`, `'C'`, `'D'`).
- **Integer Overflow & `long` Fix:** Multiplying `int` values past `Integer.MAX_VALUE` (`2,147,483,647`) wraps silently; casting/promoting to `long` (`(long) total * houses`) prevents overflow.
- **1-D & 2-D Arrays:** `int[]` stores 12 monthly usage figures, and `int[][]` stores 12 months of usage across 3 houses (`[3][12]`).
- **SSH Authentication:** Uses an ED25519 keypair (`id_ed25519` / `id_ed25519.pub`) to push securely to GitHub via `git@github.com:<user>/<repo>.git`.

## Daily Hands-on Task
- Implemented [`MonthlyUsageAnalyser.java`](required%20files/MonthlyUsageAnalyser.java) with:
  - `int[]` of 12 monthly usage readings (`Jan`–`Dec`) and `static final` slab constants
  - Total, integer-division vs cast `double` average, max, and min calculations
  - `char` grade assignment via the ternary operator (`gradeForUsage`)
  - Township-scale `int` overflow demonstration and `long` fix
  - `int[][]` 2-D array analysis across 3 houses × 12 months
- Compiled cleanly with `javac -Xlint:all --release 21` and captured actual execution output in [`output.txt`](output.txt).
- Documented SSH key generation (`ssh-keygen -t ed25519`) and new GitHub repo push steps in [`ssh_github_setup.md`](required%20files/ssh_github_setup.md) (local `%USERPROFILE%\.ssh` currently has no keys and `gh` CLI is not installed, so SSH key creation/upload requires interactive GitHub account login).

## Deliverable
- [`required files/MonthlyUsageAnalyser.java`](required%20files/MonthlyUsageAnalyser.java)
- [`required files/ssh_github_setup.md`](required%20files/ssh_github_setup.md)
- [`output.txt`](output.txt)

## Git Commit
`day-2: language-fundamentals`

## Done When
- `MonthlyUsageAnalyser.java` compiles with zero warnings and runs from terminal
- Output verified for 12-month totals, cast average, ternary `char` grade, `long` overflow fix, and 3-house 2-D array summary
- SSH & GitHub setup steps documented and Day 2 changes committed and pushed

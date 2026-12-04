# Day 4 — OOP Concepts + Debugging (Conditional Breakpoint, Watch & Hot Code Replace)

## Topic
Object-Oriented Programming (`BankAccount` Encapsulation, Static Members, Chained Constructors, `equals`/`hashCode`, Layered Packages) + Interactive Debugging

## TOC Sub-topics Covered
- Encapsulation (`private` fields, validated mutators) and `static` class counters
- Constructor chaining with `this(...)`
- `equals(Object)` and `hashCode()` contract with `Objects`
- Multi-package architecture (`model`, `service`, `app`)
- Debugging with conditional breakpoints, Watch expressions, and Hot Code Replace (HCR)

## Key Concepts (Session)
- **Encapsulation & Validation:** Keeping `accountNumber`, `holderName`, `balance`, and `accountType` `private` ensures all mutations go through validated constructors, `deposit()`, and `withdraw()`.
- **`static` Counter:** `private static int totalAccountsCreated` tracks how many `BankAccount` instances have been constructed across the JVM.
- **Chained Constructors:** Two-arg and three-arg constructors delegate via `this(...)` to a single validated 4-arg master constructor.
- **`equals` / `hashCode`:** Two `BankAccount` objects are equal when their `accountNumber` matches, ensuring `HashSet` and `Map` collections behave consistently.
- **Debugging Workflow:** Setting a conditional breakpoint (`amount == balance`) skips valid cases and pauses right on the edge case; Watch expressions (`amount`, `balance`, `amount >= balance`) reveal the off-by-one bug, and Hot Code Replace applies `if (amount > balance)` live without restarting.

## Daily Hands-on Task
- Created a 3-package Java application inside [`required files/`](required%20files/):
  - [`model/BankAccount.java`](required%20files/model/BankAccount.java) — `private` fields, `static totalAccountsCreated`, 3 chained constructors, validated `deposit()`/`withdraw()`, and `equals()`/`hashCode()`.
  - [`service/BankService.java`](required%20files/service/BankService.java) — manages registered accounts, deposits, withdrawals, and transfers.
  - [`app/BankApp.java`](required%20files/app/BankApp.java) — exercises all 3 chained constructors, full-balance withdrawal (`2500.00`), negative/overdraft guards, and `HashSet` equality checks.
  - [`debugging_guide.md`](required%20files/debugging_guide.md) — documents the planted `if (amount >= balance)` bug in `withdraw()`, conditional breakpoint, Watch expressions, and Hot Code Replace fix.
- Compiled with debug symbols (`javac -g -Xlint:all --release 21`) and captured program execution output in [`output.txt`](output.txt).

## Deliverable
- [`required files/model/BankAccount.java`](required%20files/model/BankAccount.java)
- [`required files/service/BankService.java`](required%20files/service/BankService.java)
- [`required files/app/BankApp.java`](required%20files/app/BankApp.java)
- [`required files/debugging_guide.md`](required%20files/debugging_guide.md)
- [`output.txt`](output.txt)

## Git Commit
`day-4: oop-concepts`

## Done When
- `BankAccount` implements `private` fields, `static` counter, 3 chained constructors, validated `deposit`/`withdraw`, and `equals`/`hashCode` across `model`/`service`/`app` packages
- Planted `withdraw()` bug, conditional breakpoint, Watch expressions, and Hot Code Replace fix documented and verified
- Day 4 committed and pushed to `origin/main`

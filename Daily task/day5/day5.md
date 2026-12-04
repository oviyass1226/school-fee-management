# Day 5 — Inheritance, Polymorphism & Git Merge/Rebase

## Topic
Inheritance, Polymorphism (Abstract Classes, Interfaces, Overloading & Overriding) + Pair Git Merge Conflict & Rebase

## TOC Sub-topics Covered
- Abstract classes (`Payment`) and concrete subclasses (`CardPayment`, `UpiPayment`, `CashPayment`)
- Interface capability contracts (`Refundable` with `default` method)
- Compile-time polymorphism (overloaded `pay()` methods) vs runtime polymorphism (`process()`, `instanceof Refundable`)
- Pair Git workflow: merge conflict creation/resolution and `git rebase main`

## Key Concepts (Session)
- **Abstract Base Class (`Payment`):** Defines shared fields (`transactionId`, `amount`, `settled`), validation, overloaded `pay()`, `pay(String)`, and `pay(String, double)` methods, and an abstract `process()` hook.
- **Interface (`Refundable`):** Models electronic refund capability implemented by `CardPayment` and `UpiPayment`, while `CashPayment` intentionally omits it.
- **Polymorphism:** `Payment[]` dispatches `process()` dynamically at runtime, while overloaded `pay(...)` methods resolve at compile time.
- **Git Conflict & Rebase:** Two branches modifying the same line produce a `CONFLICT (content)` that is resolved manually and committed; a second branch lagging behind `main` is replayed cleanly onto the updated `main` using `git rebase main`.

## Daily Hands-on Task
- Implemented the Payment hierarchy inside [`required files/`](required%20files/):
  - [`Refundable.java`](required%20files/Refundable.java)
  - [`Payment.java`](required%20files/Payment.java)
  - [`CardPayment.java`](required%20files/CardPayment.java)
  - [`UpiPayment.java`](required%20files/UpiPayment.java)
  - [`CashPayment.java`](required%20files/CashPayment.java)
  - [`PaymentDemo.java`](required%20files/PaymentDemo.java)
- Documented the pair Git exercise in [`git_conflict_rebase_notes.md`](required%20files/git_conflict_rebase_notes.md).
- Compiled (`javac -Xlint:all --release 21`), ran `PaymentDemo`, and executed the real Git merge-conflict + `git rebase main` workflow, saving all captured outputs to [`output.txt`](output.txt).

## Deliverable
- [`required files/Refundable.java`](required%20files/Refundable.java)
- [`required files/Payment.java`](required%20files/Payment.java)
- [`required files/CardPayment.java`](required%20files/CardPayment.java)
- [`required files/UpiPayment.java`](required%20files/UpiPayment.java)
- [`required files/CashPayment.java`](required%20files/CashPayment.java)
- [`required files/PaymentDemo.java`](required%20files/PaymentDemo.java)
- [`required files/git_conflict_rebase_notes.md`](required%20files/git_conflict_rebase_notes.md)
- [`output.txt`](output.txt)

## Git Commit
`day-5: inheritance-polymorphism`

## Done When
- `PaymentDemo` compiles with zero warnings and demonstrates `Payment` hierarchy, `Refundable` interface, and overloaded `pay()` methods
- Pair merge conflict resolved and second branch rebased onto `main`
- Day 5 committed and pushed to `origin/main`

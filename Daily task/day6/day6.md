# Day 6 — Exception Handling

## Topic
Exception Handling (Checked vs Unchecked Exceptions, Chained Causes, Multi-Catch, `finally` Audit)

## TOC Sub-topics Covered
- Custom checked (`InsufficientStockException`) and unchecked (`InvalidQuantityException`) exceptions
- Exception chaining (`Throwable cause`)
- Multi-catch (`catch (InsufficientStockException | InvalidQuantityException e)`)
- Guaranteed cleanup/auditing with `finally`

## Daily Hands-on Task
- Implemented [`OrderProcessor.java`](required%20files/OrderProcessor.java) with [`InsufficientStockException.java`](required%20files/InsufficientStockException.java) and [`InvalidQuantityException.java`](required%20files/InvalidQuantityException.java).
- Demonstrated chained causes, multi-catch handling, and `finally` audit logging.
- Recorded 2 stack traces and Copilot Chat's explanation review (marking what was right vs wrong/incomplete) in [`copilot_stacktrace_review.md`](required%20files/copilot_stacktrace_review.md).
- Captured actual execution output in [`output.txt`](output.txt).

## Deliverable
- [`required files/InsufficientStockException.java`](required%20files/InsufficientStockException.java)
- [`required files/InvalidQuantityException.java`](required%20files/InvalidQuantityException.java)
- [`required files/OrderProcessor.java`](required%20files/OrderProcessor.java)
- [`required files/copilot_stacktrace_review.md`](required%20files/copilot_stacktrace_review.md)
- [`output.txt`](output.txt)

## Git Commit
`day-6: exception-handling`

## Done When
- Custom checked and unchecked exceptions compile and execute with chained causes, multi-catch, and `finally` audit
- 2 stack traces reviewed and `output.txt` captured

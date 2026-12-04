# Copilot Chat Stack Trace Review — Day 6

## Stack Trace 1: `InsufficientStockException` (Chained `IllegalStateException`)
- **Copilot Explanation Summary:** Identified that `OrderProcessor.processOrder` threw a checked `InsufficientStockException` because `qty (10) > available (5)`, wrapped around an `IllegalStateException` cause, and was caught by the multi-catch block in `main`.
- **What was Right:** Accurately pinpointed the exact line (`OrderProcessor.java:24`), explained checked vs unchecked propagation, and noted the `finally` audit block still ran before `main` caught it.
- **What was Wrong / Incomplete:** Initially suggested removing the `throws InsufficientStockException` declaration, which would break compilation unless changed to a `RuntimeException`.

## Stack Trace 2: `InvalidQuantityException` (Chained `NumberFormatException`)
- **Copilot Explanation Summary:** Explained that `Integer.parseInt("abc")` threw `NumberFormatException`, which `parseQuantity` wrapped into `InvalidQuantityException` to preserve the original cause.
- **What was Right:** Correctly traced `parseQuantity` -> `processOrder` -> `main` multi-catch and highlighted `e.getCause()` preserving the root `NumberFormatException`.
- **What was Wrong / Incomplete:** Missed that `finally` in `processOrder` executed *before* the exception reached the `catch` block in `main`.

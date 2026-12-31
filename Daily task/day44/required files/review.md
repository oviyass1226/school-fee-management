# Day 44 — AI Code Review & Peer Review

## Part 1: 5 AI-Generated JS Async/Closure Bugs Fixed
1. **Loop Closure (`var` -> `let`)**: `for (var i = 0; ...)` shared one function-scoped `i`, returning `[3, 3, 3]`. Changed to `let` for `[0, 1, 2]`.
2. **`async` inside `forEach`**: `ids.forEach(async ...)` does not await promises. Replaced with `Promise.all(ids.map(...))`.
3. **Missing `res.ok` check**: `fetch()` only rejects on network errors, not HTTP 4xx/5xx. Added `if (!res.ok) throw new Error(...)`.
4. **Missing `return` in `.then()`**: Omitting `return` resolved the chain to `undefined`. Added explicit return.
5. **Shared mutable closure state**: Moved `count` inside `createRateLimiter(limit)` so each instance tracks its own quota.

## Part 2: Peer Code Review — Backend Patterns & Logging
- **SOLID & Design Patterns**:
  - Constructor injection ensures services depend on abstractions (`PaymentStrategy`, `StudentRepository`, `EmailSender`).
  - `Map<String, PaymentStrategy>` + `PaymentGatewayFactory` avoids `if/else` chains when adding new payment providers.
  - `ThirdPartyGatewayAdapter` isolates legacy SDK signatures; `PaymentReceipt.Builder` keeps receipts immutable.
- **Structured Logging & Monitoring**:
  - SLF4J log levels: `INFO` for startup/success, `WARN` for client validation errors, `ERROR` for unexpected service failures.
  - `OncePerRequestFilter` (`CorrelationIdFilter`) sets `MDC("correlationId")` and clears it in `finally` to prevent thread-pool leaks.
  - Sensitive data (passwords, JWTs, raw emails) is excluded or masked (`a***@example.com`).

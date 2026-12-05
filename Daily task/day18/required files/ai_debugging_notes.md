# Day 18 — Using Copilot / AI for Debugging & Stack Trace Interpretation

## 1. IDE Debugging Workflow
- **Breakpoints & Call Stack:** Pause at the failing frame (`printUpperEmailBuggy`, `computeInstallmentBuggy`) to inspect local variables (`email == null`, `months.size() == 0`).
- **Watch Expressions:** Evaluate `emails.get(id)` and `months.isEmpty()` before the exception is thrown.

## 2. Interpreting Stack Traces with AI
1. **Stack Trace #1 (`NullPointerException`):**
   - **AI Diagnosis:** `emails.get("S999")` returned `null` because `"S999"` is absent from the `Map`, and calling `.toUpperCase()` dereferenced `null`.
   - **Fix Applied:** Added null/blank guard in `formatEmailFixed`, returning `"N/A"` safely.
2. **Stack Trace #2 (`ArithmeticException: / by zero`):**
   - **AI Diagnosis:** `months.size()` evaluated to `0` for `List.of()`, causing integer division by zero in `computeInstallmentBuggy`.
   - **Fix Applied:** Added `months == null || months.isEmpty()` guard in `computeInstallmentFixed` to return `totalFee` as a single lump sum.

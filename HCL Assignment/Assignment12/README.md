# Assignment 12 — JavaScript Fundamentals

## 1. `let` and `const` Scope
- `const` is block-scoped and cannot be reassigned (used for DOM element references like `gradeForm`, `studentList`, and per-event values like `name`, `mark`, `status`).
- `let` is block-scoped and allows reassignment (used for `nextId` which increments on each form submission).

## 2. Why HTTP Response Status Must Be Checked
`fetch()` only rejects its Promise on network failures (e.g., offline, DNS error). An HTTP `404 Not Found` or `500 Internal Server Error` still resolves the Promise with `response.ok === false`. Checking `if (!response.ok) throw new Error(...)` ensures HTTP errors are caught in `try/catch` instead of silently parsing error payloads as valid JSON.

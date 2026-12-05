# Day 18 — IDE and Debugging (AI Integration)

## Topic
IDE and Debugging — Using Copilot for Debugging Assistance & Interpreting Stack Traces with AI

## TOC Sub-topics Covered
- IDE breakpoints, call stack inspection, and variable watches
- Using Copilot / AI to interpret Java stack traces (`NullPointerException`, `ArithmeticException`)
- Verifying AI-suggested fixes with guarded implementations

## Key Concepts (Session)
- **Reading Stack Traces:** Identify the exception type, message, and the first application frame (`DebuggingPracticeApp.java:<line>`) rather than library frames.
- **AI-Assisted Debugging:** Pasting the exact stack trace + surrounding method into Copilot Chat speeds up root-cause analysis, while the developer verifies edge cases and business logic.

## Daily Hands-on Task
- Implemented [`DebuggingPracticeApp.java`](required%20files/DebuggingPracticeApp.java) to reproduce and capture two stack traces (`NullPointerException` and `ArithmeticException: / by zero`) and verify their fixed counterparts.
- Documented the AI stack-trace interpretation and fixes in [`ai_debugging_notes.md`](required%20files/ai_debugging_notes.md).
- Compiled with debug symbols (`javac -g -Xlint:all --release 21`) and captured actual output in [`output.txt`](output.txt).

## Deliverable
- [`required files/DebuggingPracticeApp.java`](required%20files/DebuggingPracticeApp.java)
- [`required files/ai_debugging_notes.md`](required%20files/ai_debugging_notes.md)
- [`output.txt`](output.txt)

## Git Commit
`day-18: ide-and-debugging`

## Done When
- `DebuggingPracticeApp` compiles with `-g` and zero warnings, prints both stack traces, and verifies both fixes in `output.txt`

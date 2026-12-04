# Day 10 — Memory Management

## Topic
JVM Memory Management (`-Xss`, `-Xmx`, GC Logging, `String` vs `StringBuilder`, `Integer` Cache)

## TOC Sub-topics Covered
- Stack frames and `StackOverflowError` depth under `-Xss256k` vs `-Xss1m`
- Heap exhaustion (`OutOfMemoryError`) under `-Xmx64m`
- `String +=` vs `StringBuilder` allocation & timing
- `-Xlog:gc` garbage collection logs and `Integer` cache `==` pitfall (`-128..127`)

## Daily Hands-on Task
- Implemented [`MemoryLab.java`](required%20files/MemoryLab.java) and recorded actual JVM measurements in [`output.txt`](output.txt) and the table below:

| Experiment | Configuration / Input | Observed Result |
|---|---|---|
| `StackOverflowError` | `-Xss256k` | Depth = 2,923 |
| `StackOverflowError` | `-Xss1m` | Depth = 21,440 |
| `OutOfMemoryError` | `-Xmx64m` | `Java heap space` at 61M/64M |
| `String +=` vs `StringBuilder` | 20,000 appends | `String +=` 75 ms vs `StringBuilder` 2 ms |
| `Integer` cache `==` | `127 == 127` vs `128 == 128` | `true` for 127; `false` for 128 (`equals()` is `true`) |

## Deliverable
- [`required files/MemoryLab.java`](required%20files/MemoryLab.java)
- [`output.txt`](output.txt)

## Git Commit
`day-10: memory-management`

## Done When
- All memory experiments run and results are recorded in the table and `output.txt`

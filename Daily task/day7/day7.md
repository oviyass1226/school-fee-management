# Day 7 — Collections Framework (Lists, Sets, Queues & Iterators)

## Topic
Collections Framework (`ArrayList`, `LinkedHashSet`, `ArrayDeque`, `PriorityQueue`, `Iterator.remove()`, `ArrayList` vs `LinkedList` Benchmark)

## TOC Sub-topics Covered
- `ArrayList` ordered catalogue vs `LinkedHashSet` insertion-ordered de-duplication
- `ArrayDeque` FIFO waitlist and `PriorityQueue` custom `Comparator` (faculty-first)
- Safe removal during iteration via `Iterator.remove()`
- Performance comparison: `ArrayList` vs `LinkedList` for head inserts and `get(i)`

## Daily Hands-on Task
- Implemented [`LibraryWaitlistApp.java`](required%20files/LibraryWaitlistApp.java) covering all 5 collection operations and a 20,000-element `System.nanoTime()` benchmark.
- Captured actual execution output in [`output.txt`](output.txt).

## Deliverable
- [`required files/LibraryWaitlistApp.java`](required%20files/LibraryWaitlistApp.java)
- [`output.txt`](output.txt)

## Git Commit
`day-7: collections-framework`

## Done When
- Library Waitlist compiles and runs with all collection operations and `ArrayList` vs `LinkedList` timings recorded

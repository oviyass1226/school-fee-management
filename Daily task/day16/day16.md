# Day 16 — Concurrency Essentials (Price Aggregator)

## Topic
Concurrency (`ExecutorService` + `Callable`, `CompletableFuture.allOf`, `exceptionally`)

## Daily Hands-on Task
- Implemented [`PriceAggregatorApp.java`](required%20files/PriceAggregatorApp.java) fetching from 3 simulated slow suppliers sequentially, via `ExecutorService + Callable`, and via `CompletableFuture.allOf` with `.exceptionally(...)` fault handling.
- Captured actual timings and outputs in [`output.txt`](output.txt).

## Deliverable
- [`required files/PriceAggregatorApp.java`](required%20files/PriceAggregatorApp.java)
- [`output.txt`](output.txt)

## Git Commit
`day-16: concurrency-essentials`

## Done When
- Sequential, `ExecutorService`, and `CompletableFuture.allOf` timings and `exceptionally` recovery are verified in `output.txt`

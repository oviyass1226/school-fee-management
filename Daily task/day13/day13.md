# Day 13 — Functional Programming

## Topic
Functional Interfaces (`Predicate`, `Function`, `Consumer`, `Supplier`) & Method References

## Daily Hands-on Task
- Implemented [`ProductFilterEngine.java`](required%20files/ProductFilterEngine.java) using composed `Predicate` filters (`inStock.and(isElectronics).and(under3000)`), `Function.andThen` chains, `Consumer` (`System.out::println`), `Supplier` default factory, and method references (`Product::inStock`, `Product::isElectronics`, `Product::summaryLine`, `System.out::println`).
- Captured actual execution output in [`output.txt`](output.txt).

## Deliverable
- [`required files/ProductFilterEngine.java`](required%20files/ProductFilterEngine.java)
- [`output.txt`](output.txt)

## Git Commit
`day-13: functional-programming`

## Done When
- Product Filter Engine compiles and runs cleanly with composed functional interfaces and method references

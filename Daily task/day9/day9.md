# Day 9 — Generics & Try-With-Resources

## Topic
Generics (`Pair<K,V>`, Bounded Type Parameters, Wildcards) + `AutoCloseable` & `try-with-resources`

## TOC Sub-topics Covered
- Generic class `Pair<K,V>` and bounded class `Box<T extends Number>`
- Generic method `<T extends Comparable<T>> T max(List<T>)`
- Upper-bounded (`? extends Number`) and lower-bounded (`? super Integer`) wildcards
- Reading `products.csv` with `try-with-resources` and custom `AutoCloseable` LIFO close order

## Daily Hands-on Task
- Implemented [`GenericToolkitApp.java`](required%20files/GenericToolkitApp.java) with [`products.csv`](required%20files/products.csv) and captured output in [`output.txt`](output.txt).

## Deliverable
- [`required files/GenericToolkitApp.java`](required%20files/GenericToolkitApp.java)
- [`required files/products.csv`](required%20files/products.csv)
- [`output.txt`](output.txt)

## Git Commit
`day-9: generics`

## Done When
- Generic Toolkit compiles and runs cleanly, reading `products.csv` and showing LIFO `AutoCloseable` close order

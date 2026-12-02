# Functional Interfaces, Stream Operations, and Modern Java (8–21)

This one-page summary explains the functional interfaces, Stream API operations, and Modern Java features used in **Assignment 1** and **Assignment 2**.

---

## 1. Functional Interfaces (`java.util.function`) — Assignment 1

A functional interface contains a single abstract method (SAM) and can be implemented concisely using lambda expressions or method references.

- **`Predicate<Student>` (`boolean test(Student t)`)**  
  Used to evaluate a boolean condition on each student. In `Assignment1App`, `hasPassed = student -> student.marks() >= 50` encapsulates the pass threshold rule and is passed to `Stream.filter(...)` to retain only students scoring 50 or above.

- **`Function<Student, String>` (`String apply(Student t)`)**  
  Used to transform an input value of one type into another type. Here, `toDisplayString` maps each passing `Student` record into a formatted display string (`ID`, `Name`, `Marks`, `Status`) inside `Stream.map(...)`.

- **`Consumer<String>` (`void accept(String t)`)**  
  Represents an operation that accepts a single input and returns no result (`void`), performing a side effect. Using the method reference `System.out::println`, `printLine` prints headers and consumes each transformed display string in `Stream.forEach(...)`.

---

## 2. Stream Pipeline Operations — Assignments 1 & 2

A Java Stream processes elements from a source collection (`List<Student>`) declaratively through lazy intermediate operations followed by an eager terminal operation, without mutating the original collection.

- **Source & Intermediate Operations (Lazy):**
  - `stream()`: Opens a sequential stream over the immutable `List<Student>`.
  - `filter(Predicate)`: Keeps only elements matching a condition (passing students with `marks >= 50`, or matching a target `studentId`).
  - `map(Function)`: Transforms `Student` objects into formatted `String` lines or table rows.
  - `mapToInt(ToIntFunction)`: Converts `Stream<Student>` into a primitive `IntStream` (`Student::marks`), avoiding boxing overhead for numeric aggregations.

- **Terminal Operations (Eager):**
  - `forEach(Consumer)`: Executes the `Consumer` action on every element in the pipeline.
  - `count()`: Returns the total number of passing students as a `long`.
  - `max()` / `average()`: Built-in `IntStream` reductions returning `OptionalInt` and `OptionalDouble`, safely unwrapped via `.orElse(...)`.
  - `findFirst()`: Short-circuits the stream upon finding the first matching student and returns `Optional<Student>`.
  - `collect(Collectors.joining(...))`: Combines formatted student rows into a single multi-line string for the final report.

---

## 3. Modern Java Enhancements (Java 8–21) — Assignment 2

- **`record Student(...)` (Java 16+):** Replaces boilerplate constructors, getters, `equals`, `hashCode`, and `toString` while enforcing input validation inside a compact constructor.
- **`Optional<Student>` (Java 8+):** Models potentially absent search results explicitly. Using `.map(...)` and `.orElse(...)` handles missing student IDs (`S999`) gracefully without `null` checks or exceptions.
- **`switch` Expression (Java 14+):** Maps `marks / 10` directly to letter grades (`A+` through `F`) using arrow labels (`->`), eliminating fall-through bugs and returning a value cleanly.
- **Text Blocks (`""" ... """`, Java 15+) with `.formatted(...)`:** Preserves multi-line report layout cleanly without escaped `\n` sequences or string concatenation clutter.


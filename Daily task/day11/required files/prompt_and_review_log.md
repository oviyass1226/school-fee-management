# Day 11 — Prompt & Review Drill

## 1. Vague vs Specific Prompt Comparison (Student POJO)
- **Vague Prompt:** *"Create a Java Student class."*
  - **Result:** Public mutable fields, no validation, missing `equals`/`hashCode`, no `toString`, no bounds on GPA.
- **Specific Prompt:** *"Create a Java 21 Student POJO with private final id, name, grade, validated gpa (0.0–10.0), constructor null/blank checks, equals/hashCode on id, and formatted toString."*
  - **Result:** Complete, safe, encapsulated POJO with invariant checks and proper `equals`/`hashCode`.

## 2. Issues Found and Fixed in Generated `StudentService` (5 Issues)
1. **NullPointerException on `register(null)`:** Added explicit `if (student == null)` guard.
2. **Silent Overwrite on Duplicate ID:** Added `store.containsKey(student.getId())` check throwing `IllegalArgumentException`.
3. **Raw `null` Return from `findById`:** Refactored to return `Optional<Student>` with blank-ID guard.
4. **Mutable Internal Collection Leak:** Wrapped `store.values()` in `Collections.unmodifiableCollection(...)`.
5. **Untrimmed Lookup Keys:** Normalized `id.trim()` in `findById` to match trimmed `Student.id`.

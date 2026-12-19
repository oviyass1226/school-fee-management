# Day 30 — Validation & Error Handling (`ProblemDetail` + `@ValidIsbn`)

## Topic
Bean Validation, Custom `@ValidIsbn` Annotation, and `@RestControllerAdvice` Returning RFC 7807 `ProblemDetail`

## Daily Hands-on Task
- Added Bean Validation and custom `@ValidIsbn` annotation inside [`required files/`](required%20files/):
  - [`ValidIsbn.java`](required%20files/src/main/java/com/books/ValidIsbn.java) & [`IsbnValidator.java`](required%20files/src/main/java/com/books/IsbnValidator.java) — validates 10-digit or 13-digit ISBNs (with optional hyphens).
  - [`BookRequest.java`](required%20files/src/main/java/com/books/BookRequest.java) — `@NotBlank`, `@ValidIsbn`, `@Min(1450)`.
  - [`GlobalExceptionHandler.java`](required%20files/src/main/java/com/books/GlobalExceptionHandler.java) — `@RestControllerAdvice` returning `ProblemDetail` (`400 Bad Request`) with an `errors` list of `{field, message}` entries.
- Built with `mvn clean package`, ran on port `8087`, and verified valid (`201`) and invalid (`400 ProblemDetail`) requests in [`output.txt`](output.txt).

## Deliverable
- [`required files/src/main/java/com/books/ValidIsbn.java`](required%20files/src/main/java/com/books/ValidIsbn.java)
- [`required files/src/main/java/com/books/GlobalExceptionHandler.java`](required%20files/src/main/java/com/books/GlobalExceptionHandler.java)
- [`output.txt`](output.txt)

## Git Commit
`day-30: validation-error-handling`

## Done When
- Custom `@ValidIsbn` and `ProblemDetail` field-error list verified against running server

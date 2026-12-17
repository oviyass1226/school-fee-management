# Day 28 — RESTful API Development (Content Negotiation, `PATCH`, Nested Resources)

## Topic
Extending the Books API: JSON/XML Content Negotiation (`Accept` header), `PATCH` Partial Updates, and Nested `/api/authors/{id}/books`

## Daily Hands-on Task
- Extended the Books API inside [`required files/`](required%20files/):
  - Added `jackson-dataformat-xml` in [`pom.xml`](required%20files/pom.xml) to support `application/json` and `application/xml` responses via the `Accept` header.
  - Added `PATCH /api/books/{id}` using [`BookPatchRequest.java`](required%20files/src/main/java/com/books/BookPatchRequest.java) for partial updates.
  - Added nested `GET /api/authors/{id}/books` in [`BookExtendedController.java`](required%20files/src/main/java/com/books/BookExtendedController.java).
- Built with `mvn clean package`, ran on port `8086`, and captured live JSON, XML, `PATCH`, and nested endpoint responses in [`output.txt`](output.txt).

## Deliverable
- [`required files/pom.xml`](required%20files/pom.xml)
- [`required files/src/main/java/com/books/BookExtendedController.java`](required%20files/src/main/java/com/books/BookExtendedController.java)
- [`output.txt`](output.txt)

## Git Commit
`day-28: restful-api-development`

## Done When
- JSON & XML `Accept` negotiation, `PATCH /api/books/{id}`, and `GET /api/authors/{id}/books` verified against running server

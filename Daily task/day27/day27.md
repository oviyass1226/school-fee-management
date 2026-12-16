# Day 27 — RESTful API Development (1)

## Topic
Spring Boot RESTful Books API (In-Memory Storage, CRUD, Query Param Search, `201 + Location`, `204 No Content`)

## Daily Hands-on Task
- Built a Spring Boot 3.4.3 Books API inside [`required files/`](required%20files/):
  - [`Book.java`](required%20files/src/main/java/com/books/Book.java) & [`BookRequest.java`](required%20files/src/main/java/com/books/BookRequest.java) — DTOs with Bean Validation (`@NotBlank`, `@Min`).
  - [`BookController.java`](required%20files/src/main/java/com/books/BookController.java) — `ConcurrentHashMap` in-memory store, `GET /api/books?title=&author=`, `GET /api/books/{id}`, `POST /api/books` (`201 Created` + `Location` header), `PUT /api/books/{id}`, and `DELETE /api/books/{id}` (`204 No Content`).
  - [`books_api.postman_collection.json`](required%20files/books_api.postman_collection.json) — Postman collection for all 5 endpoints.
- Built with `mvn clean package`, ran the JAR, and verified all HTTP status codes and responses in [`output.txt`](output.txt).

## Deliverable
- [`required files/pom.xml`](required%20files/pom.xml)
- [`required files/src/main/java/com/books/BookController.java`](required%20files/src/main/java/com/books/BookController.java)
- [`required files/books_api.postman_collection.json`](required%20files/books_api.postman_collection.json)
- [`output.txt`](output.txt)

## Git Commit
`day-27: restful-api-development(1)`

## Done When
- Books API builds cleanly, returns `201 + Location` on create, `204` on delete, and supports `?title=` / `?author=` search

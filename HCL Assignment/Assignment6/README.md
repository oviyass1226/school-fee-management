# Assignment 6 — Spring Core, Spring Boot, and REST

## Question
1. Develop a Spring Boot REST service for managing student records.
2. Separate controller, service, repository, entity, and DTO responsibilities.
3. Implement `GET`, `POST`, `PUT`, `PATCH`, and `DELETE` operations where appropriate.
4. Validate incoming data using Bean Validation and `@Valid`.
5. Implement centralized error handling using `@ControllerAdvice`.
6. Document the API endpoints and request/response formats using OpenAPI.

## Structure
- `entity/Student.java` — JPA entity (`students` table, H2 in-memory).
- `dto/StudentRequest.java`, `dto/StudentPatchRequest.java`, `dto/StudentResponse.java` — validated request/response DTOs.
- `repository/StudentRepository.java` — Spring Data JPA repository.
- `service/StudentService.java` — transactional business logic and duplicate roll-number checks.
- `controller/StudentController.java` — `GET`, `POST`, `PUT`, `PATCH`, `DELETE` endpoints with `@Valid` and OpenAPI annotations.
- `exception/GlobalExceptionHandler.java` — `@RestControllerAdvice` handling `400`, `404`, `409`, and `500`.
- `config/OpenApiConfig.java` — OpenAPI/Swagger UI metadata (`/v3/api-docs`, `/swagger-ui/index.html`).

## Run & Test
```powershell
mvn -f "Assignment6/pom.xml" clean test
mvn -f "Assignment6/pom.xml" spring-boot:run
```

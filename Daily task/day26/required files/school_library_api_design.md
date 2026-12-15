# School Library REST API Design & Endpoint Critique

## Part 1 — School Library REST API Design

### Core Resources
- `/api/v1/books` — Library book catalog
- `/api/v1/members` — Students and faculty members
- `/api/v1/loans` — Book checkout / return transactions
- `/api/v1/reservations` — Hold requests for checked-out books

### Endpoint Specification

| Resource | HTTP Method | URL | Request / Query | Success Status | Error Statuses |
|---|---|---|---|---|---|
| List / Filter Books | `GET` | `/api/v1/books` | `?title=&author=&available=true&page=0&size=20` | `200 OK` | `400 Bad Request` |
| Get Book | `GET` | `/api/v1/books/{bookId}` | Path `bookId` | `200 OK` | `404 Not Found` |
| Add Book | `POST` | `/api/v1/books` | JSON body (`isbn`, `title`, `author`, `copies`) | `201 Created` (`Location` header) | `400`, `409 Conflict` |
| Update Book | `PUT` / `PATCH` | `/api/v1/books/{bookId}` | Full (`PUT`) or partial (`PATCH`) JSON | `200 OK` | `400`, `404` |
| Remove Book | `DELETE` | `/api/v1/books/{bookId}` | Path `bookId` | `204 No Content` | `404`, `409 Conflict` (active loans) |
| Register Member | `POST` | `/api/v1/members` | JSON (`studentId`, `name`, `role`) | `201 Created` | `400`, `409 Conflict` |
| Member's Loans | `GET` | `/api/v1/members/{memberId}/loans` | `?status=ACTIVE` | `200 OK` | `404 Not Found` |
| Borrow Book | `POST` | `/api/v1/loans` | JSON (`bookId`, `memberId`, `dueDate`) | `201 Created` | `400`, `404`, `409 Conflict` (no copies) |
| Return Book | `PATCH` | `/api/v1/loans/{loanId}` | JSON (`{"status": "RETURNED"}`) | `200 OK` | `404`, `422 Unprocessable Entity` |
| Cancel Reservation | `DELETE` | `/api/v1/reservations/{reservationId}` | Path `reservationId` | `204 No Content` | `404 Not Found` |

---

## Part 2 — Critique & Fix of 10 Badly Designed Endpoints

| # | Bad Endpoint | What Is Wrong | Fixed RESTful Design |
|---|---|---|---|
| 1 | `GET /deleteBook?id=5` | `GET` must be safe & idempotent; verb `delete` in URL; ID in query param. | `DELETE /api/v1/books/5` → `204 No Content` |
| 2 | `POST /getAllBooks` | `POST` is for creation/side-effects, not reading; verb `getAll` in URL. | `GET /api/v1/books` → `200 OK` |
| 3 | `GET /createMember` | State-mutating `GET` violates HTTP safety; verb `create` in URL. | `POST /api/v1/members` (JSON body) → `201 Created` |
| 4 | `POST /updateBookStatus/5` | `POST` used for partial update; verb `update` in URL. | `PATCH /api/v1/books/5` (JSON status) → `200 OK` |
| 5 | `GET /books/searchByTitleAndAuthorAndYear` | RPC-style action name instead of resource filtering. | `GET /api/v1/books?title=...&author=...&year=...` → `200 OK` |
| 6 | `DELETE /books` | Bulk-deletes the entire collection without a target identifier. | `DELETE /api/v1/books/{bookId}` → `204 No Content` |
| 7 | `POST /borrowBook?bookId=5&memberId=12` | Verb `borrowBook` in URL; resource creation payload in query string instead of JSON body. | `POST /api/v1/loans` with `{"bookId":5,"memberId":12}` → `201 Created` |
| 8 | `GET /returnBook/99` | Mutates loan state via `GET`; verb `returnBook` in URL. | `PATCH /api/v1/loans/99` with `{"status":"RETURNED"}` → `200 OK` |
| 9 | `PUT /members/12/email/new@mail.com` | Sensitive PII (`email`) exposed in URL path; `PUT` used for single field. | `PATCH /api/v1/members/12` with `{"email":"new@mail.com"}` → `200 OK` |
| 10 | `GET /v1/api/get_Library_Book_List` | Inconsistent prefix order, `get_` verb, underscores, and PascalCase. | `GET /api/v1/books` (plural, lowercase, kebab-case) → `200 OK` |

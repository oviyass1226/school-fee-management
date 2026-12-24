# Detailed Swagger UI Testing Guide

This guide walks through starting the School Fee Management System backend, authenticating with JWT in Swagger UI, and testing every module (positive, validation, duplicate, and RBAC cases).

---

## 1. Prerequisites & Starting the Backend

1. Ensure **MySQL 8.0** is running and the `school_fee_management` database is loaded.
2. Open PowerShell and set the required environment variables:
   ```powershell
   $env:DB_USERNAME = "root"
   $env:DB_PASSWORD = "<your-mysql-password>"
   $env:JWT_SECRET  = "12345678901234567890123456789012"
   ```
3. Start the Spring Boot server on port `8080`:
   ```powershell
   mvn -f "school-fee-management\backend\pom.xml" spring-boot:run
   ```
4. Wait until the console logs `Started BackendApplication`.

---

## 2. Opening Swagger UI

- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **OpenAPI JSON:** `http://localhost:8080/v3/api-docs`

---

## 3. Step-by-Step JWT Login & Authorization

### Step 1 — Verify Unauthenticated Protection (`401`)
1. Expand **`student-controller`** → **`GET /api/students`** → **Try it out** → **Execute**.
2. Expected response: **`401 Unauthorized`**
   ```json
   {
     "status": 401,
     "error": "Unauthorized",
     "message": "Authentication required"
   }
   ```

### Step 2 — Login as `ADMIN` (`200 OK`)
1. Expand **`auth-controller`** → **`POST /api/auth/login`** → **Try it out**.
2. Paste the `ADMIN` credentials:
   ```json
   {
     "username": "admin",
     "password": "Admin@2026!"
   }
   ```
3. Click **Execute**. Expected response (`200 OK`):
   ```json
   {
     "token": "<eyJhbGciOiJIUzI1NiJ9...>",
     "tokenType": "Bearer",
     "username": "admin",
     "role": "ADMIN"
   }
   ```
4. Copy only the `token` string (without quotes).

### Step 3 — Authorize Swagger UI
1. Scroll to the top of Swagger UI and click **Authorize** (lock icon).
2. In **`bearerAuth (http, Bearer)`**, paste the copied token (do **not** type `Bearer `—Swagger adds it automatically).
3. Click **Authorize**, then **Close**.

> **Other Roles (`accountant`, `staff1`, `parent1`–`parent3`):**  
> Their existing rows in `school_fee_management.users` have placeholder hashes. To test those roles in Swagger, update their `password` column in MySQL with a 60-character BCrypt hash (`$2a$...`) first, then log in via `POST /api/auth/login`.

---

## 4. Module-by-Module Swagger Test Cases

### A. Student Management (`student-controller`)
1. **List & Paginate Students (`200 OK`):**
   - `GET /api/students` with `search=Anu`, `page=0`, `size=5`.
2. **Get Missing Student (`404 Not Found`):**
   - `GET /api/students/999999` → returns `404 Not Found`.
3. **Create Student (`201 Created`):**
   - `POST /api/students` with:
     ```json
     {
       "admissionNumber": "ADM-TEST-101",
       "studentName": "Riya Verma",
       "dateOfBirth": "2012-04-15",
       "gender": "Female",
       "classId": 1,
       "academicYear": "2026-2027",
       "active": true
     }
     ```
4. **Duplicate Admission Number (`409 Conflict`):**
   - Re-run `POST /api/students` with `"admissionNumber": "ADM-TEST-101"` → returns `409 Conflict`.
5. **Validation Error (`400 Bad Request`):**
   - `POST /api/students` with `{}` → returns `400 Validation Failed` with field messages.
6. **Update & Delete (`200 OK` / `204 No Content`):**
   - `PUT /api/students/{id}` to update name/class.
   - `DELETE /api/students/{id}` → returns `204 No Content`.

### B. Fee Management (`fee-controller`)
1. **List Categories (`200 OK`):** `GET /api/fees/categories`
2. **List Fee Structures (`200 OK`):** `GET /api/fees/structures`
3. **Create Fee Structure (`201 Created` / `409 Conflict`):**
   - `POST /api/fees/structures` with:
     ```json
     {
       "classId": 1,
       "feeCategoryId": 1,
       "academicYear": "2026-2027",
       "amount": 22000.00,
       "term": "TERM 2"
     }
     ```
   - Re-running the same combination returns `409 Conflict`.

### C. Invoice Management (`invoice-controller`)
1. **List Invoices (`200 OK`):** `GET /api/invoices`
2. **Get Invoice & Items (`200 OK`):** `GET /api/invoices/{id}` and `GET /api/invoices/{id}/items`
3. **Generate Invoice (`POST /api/invoices`):**
   ```json
   {
     "studentId": 1,
     "academicYear": "2026-2027",
     "term": "TERM 2",
     "createdBy": 4
   }
   ```
   - Duplicate `(studentId, academicYear, term)` returns `409 Conflict`.

### D. Concession Management (`concession-controller`)
1. **Create Concession Request (`201 Created`):**
   - `POST /api/concessions` with:
     ```json
     {
       "studentId": 1,
       "concessionType": "PERCENTAGE",
       "concessionValue": 10.00,
       "reason": "Merit scholarship"
     }
     ```
2. **Approve or Reject (`200 OK`):**
   - `PUT /api/concessions/{id}/approve?approvedBy=4` (recalculates unpaid/partially-paid invoice `finalAmount`).
   - `PUT /api/concessions/{id}/reject` (for another `PENDING` request).

### E. Payment & Receipt Management (`payment-controller`)
1. **Record Payment (`201 Created`):**
   - `POST /api/payments` with a unique `transactionReference`:
     ```json
     {
       "invoiceId": 1,
       "amount": 5000.00,
       "paymentMethod": "UPI",
       "transactionReference": "UPI-SWAGGER-001"
     }
     ```
2. **Overpayment Guard (`400 Bad Request`):**
   - `POST /api/payments` with `amount` greater than remaining balance → `400 Bad Request`.
3. **Duplicate Reference Guard (`409 Conflict`):**
   - Re-using `"transactionReference": "UPI-SWAGGER-001"` → `409 Conflict`.
4. **Retrieve Receipts (`200 OK`):**
   - `GET /api/payments/receipts`
   - `GET /api/payments/receipts/{id}`
   - `GET /api/payments/receipts/number/{receiptNumber}`
   - `GET /api/payments/receipts/payment/{paymentId}`

---

## 5. Troubleshooting

- **`401 Unauthorized` on protected endpoints:** Token expired or not pasted in **Authorize** (`bearerAuth`). Re-run `POST /api/auth/login` and re-authorize.
- **`403 Forbidden`:** Logged-in user's role does not permit the action (e.g., `FEE_COLLECTION_STAFF` calling `DELETE /api/students/{id}`, or `PARENT` accessing another parent's student).
- **Port `8080` already in use:** Stop any old `java` process holding port `8080` before running `mvn spring-boot:run`.

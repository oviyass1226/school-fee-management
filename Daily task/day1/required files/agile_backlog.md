# School Fee Management System — Agile Product Backlog & Definition of Done

**Repository:** `https://github.com/oviyass1226/school-fee-management`  
**Board Link (GitHub Projects):** `https://github.com/oviyass1226/school-fee-management/projects` *(ready to mirror these 8 user stories onto GitHub Projects / Jira columns: `Backlog` → `Ready` → `In Progress` → `In Review` → `Done`)*

---

## Functional Requirements Converted to User Stories (8 FRs)

| ID | FR Area | User Story | Story Points | Priority | Target Sprint |
|----|---------|------------|--------------|----------|---------------|
| **US-01** | Student Management | **As a** school administrator, **I want** to register and retrieve student records with unique IDs and class details **so that** every student can be accurately billed for school fees. | **3** | High | Sprint 1 |
| **US-02** | Fee Heads | **As a** school accountant, **I want** to define individual fee heads (tuition, transport, library) using `BigDecimal` **so that** monetary calculations remain exact without floating-point rounding errors. | **2** | High | Sprint 1 |
| **US-03** | Fee Structure | **As a** school administrator, **I want** to group fee heads into grade-level fee structures **so that** standard fee schedules can be reused across all students in a grade. | **3** | High | Sprint 1 |
| **US-04** | Invoice Generation | **As a** billing clerk, **I want** to generate itemized invoices for each student from their fee structure **so that** parents receive an accurate breakdown of total fees due. | **5** | High | Sprint 1 |
| **US-05** | Concession Strategies | **As a** school principal, **I want** to apply percentage-based or fixed-amount concessions to eligible invoices **so that** scholarships and sibling discounts are calculated consistently. | **5** | Medium | Sprint 2 |
| **US-06** | Payment Processing | **As a** cashier, **I want** to process and validate fee payments against an invoice **so that** paid amounts and remaining balances stay accurate and invalid amounts are rejected. | **5** | High | Sprint 2 |
| **US-07** | Payment Receipts | **As a** parent, **I want** to receive a payment receipt after every successful payment **so that** I have a timestamped record of the amount paid and outstanding balance. | **3** | Medium | Sprint 2 |
| **US-08** | Defaulter Tracking | **As a** fee recovery officer, **I want** to track unpaid invoices in a duplicate-free FIFO queue **so that** overdue accounts are followed up in fair chronological order. | **5** | Medium | Sprint 2 |

**Total Estimated Effort:** 31 Story Points (Fibonacci scale: 1, 2, 3, 5, 8)

---

## Definition of Done (DoD)

A user story is considered **Done** only when all of the following criteria are met:

1. **Code Complete:** Implemented in clean, readable Java following project package conventions (`com.school`) with input validation and custom exception handling where applicable.
2. **Compiled & Warning-Free:** Builds cleanly via `mvn compile` / `javac` with zero compiler errors.
3. **Unit Tested:** Automated JUnit 5 unit tests cover both normal flows and edge/error cases, and `mvn test` passes 100%.
4. **Peer/Self Reviewed:** Code checked for `BigDecimal` monetary safety, no duplicate logic, and preserved documentation.
5. **Documented:** Relevant `README.md` / daily task notes and execution output are updated.
6. **Version Controlled:** Changes committed to Git with a clear commit message and pushed to `origin`.

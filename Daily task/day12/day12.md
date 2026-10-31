# Day 12 – Payment Processing and Receipt Generation

## Objective
Implement payment processing, invoice payment tracking, and receipt generation in the School Fee Management System.

## Tasks Completed

### 1. Payment Processor
- Created the `PaymentProcessor` interface.
- Implemented `MockPaymentProcessor` to simulate successful payments.
- Added validation to reject null, zero, and negative payment amounts.

### 2. Payment Service
- Created `PaymentService` to coordinate payment processing.
- Connected the payment processor to invoice payment tracking.
- Prevented payments that exceed the outstanding invoice balance.

### 3. Invoice Payment Tracking
- Added `amountPaid` to track the amount paid.
- Added `getBalance()` to calculate the remaining fee.
- Added `recordPayment()` to update the invoice after a successful payment.
- Updated invoice status to `PARTIALLY_PAID` or `PAID` as appropriate.

### 4. Receipt Generation
- Created the `Receipt` class using the Builder Design Pattern.
- Stored receipt ID, invoice ID, payment amount, and payment date.
- Generated a receipt after each successful payment.
- Added `getReceipts()` to retrieve a copy of the receipt list.

### 5. Unit Testing
Created and updated JUnit tests for:
- Valid and invalid payments.
- Partial and full payments.
- Rejection of payments exceeding the outstanding balance.
- Receipt creation and validation.
- Receipt generation after successful payment.

### 6. Validation
- Executed `mvn test` successfully.
- Confirmed that the existing tests and new payment and receipt tests pass.

## Concepts Learned
- Java interfaces and implementation.
- Service-layer design.
- Exception handling with a custom checked exception.
- `BigDecimal` for monetary calculations.
- Invoice balance and payment status management.
- Builder Design Pattern.
- JUnit 5 unit testing.

## Files Created
- `PaymentProcessor.java`
- `MockPaymentProcessor.java`
- `PaymentService.java`
- `Receipt.java`
- `MockPaymentProcessorTest.java`
- `PaymentServiceTest.java`
- `ReceiptTest.java`

## Outcome
Successfully implemented mock payment processing, invoice payment tracking, and receipt generation with passing automated tests.

# Day 11 – Concession Strategy

## Objective
Implement a concession system using the Strategy Design Pattern to support percentage-based and fixed-amount concessions.

## Tasks Completed

### 1. Created `ConcessionStrategy` Interface
- Created a common interface named `ConcessionStrategy`.
- Declared the `applyConcession()` method to calculate the fee after applying a concession.

### 2. Implemented `PercentageConcession`
- Created a class that implements `ConcessionStrategy`.
- Calculates the concession based on a percentage of the original fee.
- Validates that the percentage is between 0 and 100.

**Example:**
- Original fee: ₹20,000
- Concession: 10%
- Final fee: ₹18,000

### 3. Implemented `FixedConcession`
- Created a class that implements `ConcessionStrategy`.
- Deducts a fixed amount from the original fee.
- Validates the concession amount and prevents the concession from exceeding the original fee.

**Example:**
- Original fee: ₹20,000
- Concession: ₹2,000
- Final fee: ₹18,000

### 4. Added Unit Tests
Created `ConcessionStrategyTest.java` to test:
- Percentage concession calculation.
- Fixed concession calculation.
- Rejection of percentages above 100.
- Rejection of fixed concessions greater than the original fee.

### 5. Validation
- Executed `mvn test` successfully.
- Confirmed that the new concession tests and existing project tests pass.

## Concepts Learned
- Strategy Design Pattern.
- Java interfaces and implementation.
- Method overriding using `@Override`.
- `BigDecimal` for monetary calculations.
- Input validation and exception handling.
- Unit testing with JUnit 5.

## Files Created
- `ConcessionStrategy.java`
- `PercentageConcession.java`
- `FixedConcession.java`
- `ConcessionStrategyTest.java`

## Outcome
Successfully implemented and tested percentage-based and fixed-amount concessions for the School Fee Management System.

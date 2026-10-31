# School Fee Management System

## Project Overview
The School Fee Management System is a Java-based console application designed to manage student fee details, invoices, concessions, payments, receipts, and unpaid invoices.

## Technologies Used
- Java
- Maven
- JUnit
- Git and GitHub
- Java Collections Framework

## Features
- Store student details.
- Create invoices and add fee heads.
- Calculate total fees using `BigDecimal`.
- Demonstrate percentage-based and fixed-amount concession strategies.
- Process mock payments and validate payment amounts.
- Track paid and outstanding invoice balances.
- Generate payment receipts.
- Track unpaid invoices using a FIFO queue.
- Handle invalid operations using custom exceptions.
- Test application functionality using JUnit.

## Project Structure
```text
school-fee-management/
├── Daily task/
│   ├── day11/
│   ├── day 12/
│   └── day 13/
├── project/
│   ├── pom.xml
│   └── src/
│       ├── main/java/com/school/
│       └── test/java/com/school/
└── README.md
```

## How to Run

1. Install the JDK and Maven.
2. Open PowerShell in the `project` folder.
3. Run the tests:

   ```powershell
   mvn test
   ```

4. Build the project:

   ```powershell
   mvn package
   ```

5. Run the console application:

   ```powershell
   java -cp target/classes com.school.Main
   ```

## Implementation Notes
- Payments use a mock payment processor; no real payment gateway is connected.
- Receipts are stored in memory.
- The defaulter queue tracks unpaid invoices added to it during execution.
- Concession strategies demonstrate fee discounts. In the current demo, the displayed discounted amount is not yet applied to the invoice balance.
- Data is stored in memory and is not persisted after the application closes.

## Testing
JUnit tests cover student and fee management, invoice operations, payment processing, receipt generation, concession strategies, and defaulter queue behavior.

## Future Enhancements
- Apply concessions directly to invoice totals.
- Add persistent database storage.
- Develop a graphical frontend.
- Add user roles and authentication.
- Integrate a real payment gateway.

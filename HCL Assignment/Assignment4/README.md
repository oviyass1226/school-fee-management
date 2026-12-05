# Assignment 4 — Maven, IDE, and Debugging

- **Assignment Number:** Assignment 4
- **Student Details:** OVIYA (`oviyass1226@gmail.com`)

---

## 1. Problem Statement
1. Create a Maven Java project using the standard directory structure (`src/main/java`, `src/test/java`, `pom.xml`).
2. Add one external dependency and explain why the project requires it.
3. Run Maven `compile`, `test`, and `package` phases.
4. Write a program with a logical defect, use breakpoints and variable inspection to identify it, and document the correction.
5. Inspect a supplied or self-created stack trace and identify the exception type, likely source, and next debugging step.

---

## 2. Approach & External Dependency
- **Standard Maven Structure:** Used `com.hcl:assignment4-maven-debugging:1.0.0` with `src/main/java` for application code, `src/test/java` for JUnit tests, and `pom.xml` targeting Java 21.
- **External Dependency (`org.junit.jupiter:junit-jupiter:5.12.2`, scope `test`):** Required to write automated, repeatable unit tests (`@Test`, `assertEquals`, `assertThrows`) executed by `maven-surefire-plugin` during `mvn test` and `mvn package`, preventing regressions when fixing logical defects.

---

## 3. Implementation
- [`pom.xml`](pom.xml) — Maven build configuration with JUnit 5, `maven-surefire-plugin`, and executable `maven-jar-plugin` manifest.
- [`src/main/java/com/hcl/assignment4/FeeDiscountCalculator.java`](src/main/java/com/hcl/assignment4/FeeDiscountCalculator.java) — discount calculation and installment parser.
- [`src/test/java/com/hcl/assignment4/FeeDiscountCalculatorTest.java`](src/test/java/com/hcl/assignment4/FeeDiscountCalculatorTest.java) — 3 JUnit 5 unit tests.

### Logical Defect Debugging & Correction
- **Planted Defect:** `calculateNetPayable(10000.00, 15.0)` originally computed `return amount - discountPercent;` (`9985.00`) instead of subtracting `15%` (`8500.00`).
- **Breakpoint & Variable Inspection:** Placed a breakpoint at `calculateNetPayable`, inspected `amount = 10000.0` and `discountPercent = 15.0` in the Variables/Watch panel, and saw `amount - discountPercent` subtracted a flat `15.0` rather than `amount * (discountPercent / 100.0)`.
- **Correction:** Replaced with `double discountAmount = amount * (discountPercent / 100.0); return amount - discountAmount;`, verified by `FeeDiscountCalculatorTest`.

### Stack Trace Inspection
```text
java.lang.NumberFormatException: For input string: "12,000"
	at java.base/java.lang.Integer.parseInt(Integer.java:626)
	at com.hcl.assignment4.FeeDiscountCalculator.calculateInstallment(FeeDiscountCalculator.java:30)
	at com.hcl.assignment4.FeeDiscountCalculator.main(FeeDiscountCalculator.java:41)
```
- **Exception Type:** `java.lang.NumberFormatException` (unchecked).
- **Likely Source:** `FeeDiscountCalculator.java:30` (`Integer.parseInt(rawAmount.trim())`) received `"12,000"` containing a comma.
- **Next Debugging Step:** Set a breakpoint at `FeeDiscountCalculator.java:30`, inspect `rawAmount`, and either strip commas (`rawAmount.replace(",", "")`) or validate/catch `NumberFormatException` with a user-friendly error message.

---

## 4. Output / Test Evidence
- `mvn clean compile test package` → `Tests run: 3, Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS`.
- Full captured Maven and JAR output is saved in [`sample_output.txt`](sample_output.txt).

---

## 5. Learning Reflection
Using Maven's standard layout and JUnit 5 turns manual console checks into automated `mvn test` verification. Combining IDE breakpoints/variable watches with stack-trace frame reading (`FeeDiscountCalculator.java:30`) makes both silent logical defects and runtime exceptions fast to isolate and fix.

# Debugging `withdraw()` — Conditional Breakpoint, Watch & Hot Code Replace

## 1. Planted Bug in `BankAccount.withdraw(double amount)`
```java
// BUGGY version:
if (amount >= balance) {
    throw new IllegalArgumentException("Insufficient funds...");
}
balance -= amount;
```
**Symptom:** Withdrawing the exact full balance (`amount == balance`, e.g., depositing `2500.00` into `ACC1001` and withdrawing `2500.00`) incorrectly throws `IllegalArgumentException: Insufficient funds`.

## 2. Debugging Setup (VS Code / IntelliJ / `jdb`)
1. **Conditional Breakpoint:**
   - Place a breakpoint inside `BankAccount.withdraw(double amount)` at the validation `if` line (`BankAccount.java:78`).
   - Set condition: `amount == balance` (or `accountNumber.equals("ACC1001") && amount > 0`).
   - The debugger skips earlier normal withdrawals and pauses only when the full-balance edge case hits.
2. **Watch Expressions:**
   - `amount` → `2500.0`
   - `balance` → `2500.0`
   - `amount >= balance` → `true` (exposes the off-by-one bug)
   - `balance - amount` → `0.0` (confirms withdrawal should be allowed)
3. **Hot Code Replace (HCR):**
   - While paused in Debug mode, change `if (amount >= balance)` to `if (amount > balance)` and save (`Ctrl+S`) / trigger **Hot Code Replace** (`Apply Code Changes`).
   - Resume execution (`F5`) — `withdraw(2500.00)` completes without throwing and leaves `balance = 0.00`.

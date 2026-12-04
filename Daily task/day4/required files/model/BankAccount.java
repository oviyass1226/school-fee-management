package model;

import java.util.Objects;

/**
 * Day 4 - OOP Concepts:
 * BankAccount demonstrating encapsulation (private fields), a static counter,
 * 3 chained constructors, validated deposit/withdraw, and equals/hashCode.
 */
public class BankAccount {

    private static int totalAccountsCreated = 0;

    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final String accountType;

    /**
     * Constructor 1: Minimal constructor chaining to Constructor 2 with zero balance.
     */
    public BankAccount(String accountNumber, String holderName) {
        this(accountNumber, holderName, 0.0);
    }

    /**
     * Constructor 2: Standard constructor chaining to Constructor 3 with SAVINGS type.
     */
    public BankAccount(String accountNumber, String holderName, double initialBalance) {
        this(accountNumber, holderName, initialBalance, "SAVINGS");
    }

    /**
     * Constructor 3: Full master constructor performing field validation.
     */
    public BankAccount(String accountNumber, String holderName, double initialBalance, String accountType) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number must not be blank.");
        }
        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Account holder name must not be blank.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        if (accountType == null || accountType.isBlank()) {
            throw new IllegalArgumentException("Account type must not be blank.");
        }
        this.accountNumber = accountNumber.trim();
        this.holderName = holderName.trim();
        this.balance = initialBalance;
        this.accountType = accountType.trim().toUpperCase();
        totalAccountsCreated++;
    }

    public static int getTotalAccountsCreated() {
        return totalAccountsCreated;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive: " + amount);
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive: " + amount);
        }
        // Fixed from planted bug: `if (amount >= balance)` rejected full-balance withdrawals
        // and `balance =+ amount` / sign error prevented proper deduction.
        if (amount > balance) {
            throw new IllegalArgumentException(
                    String.format("Insufficient funds. Requested: %.2f, Available: %.2f", amount, balance));
        }
        balance -= amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BankAccount other)) {
            return false;
        }
        return Objects.equals(accountNumber, other.accountNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNumber);
    }

    @Override
    public String toString() {
        return String.format("BankAccount[no=%s, holder=%s, type=%s, balance=%.2f]",
                accountNumber, holderName, accountType, balance);
    }
}

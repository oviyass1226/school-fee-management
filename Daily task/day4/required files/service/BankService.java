package service;

import model.BankAccount;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Service layer coordinating account registration, deposits, withdrawals, and transfers.
 */
public class BankService {

    private final Map<String, BankAccount> accounts = new LinkedHashMap<>();

    public void registerAccount(BankAccount account) {
        if (account == null) {
            throw new IllegalArgumentException("Account must not be null.");
        }
        if (accounts.containsKey(account.getAccountNumber())) {
            throw new IllegalArgumentException("Duplicate account number: " + account.getAccountNumber());
        }
        accounts.put(account.getAccountNumber(), account);
    }

    public BankAccount getAccount(String accountNumber) {
        BankAccount account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found: " + accountNumber);
        }
        return account;
    }

    public void deposit(String accountNumber, double amount) {
        getAccount(accountNumber).deposit(amount);
    }

    public void withdraw(String accountNumber, double amount) {
        getAccount(accountNumber).withdraw(amount);
    }

    public void transfer(String fromAccountNo, String toAccountNo, double amount) {
        if (Objects.equals(fromAccountNo, toAccountNo)) {
            throw new IllegalArgumentException("Source and destination accounts must differ.");
        }
        BankAccount from = getAccount(fromAccountNo);
        BankAccount to = getAccount(toAccountNo);
        from.withdraw(amount);
        to.deposit(amount);
    }

    public Collection<BankAccount> getAllAccounts() {
        return Collections.unmodifiableCollection(accounts.values());
    }
}

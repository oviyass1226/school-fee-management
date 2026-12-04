package app;

import model.BankAccount;
import service.BankService;

import java.util.HashSet;
import java.util.Set;

/**
 * Day 4 application entry point demonstrating:
 *  - 3 chained BankAccount constructors and static counter
 *  - Validated deposit and withdraw (including full-balance withdrawal fixed after debugging)
 *  - equals/hashCode contract in a HashSet
 *  - Service layer transfer operations
 */
public class BankApp {

    public static void main(String[] args) {
        BankService service = new BankService();

        // Using all 3 chained constructors
        BankAccount acc1 = new BankAccount("ACC1001", "Aarav Sharma");
        BankAccount acc2 = new BankAccount("ACC1002", "Diya Nair", 5000.00);
        BankAccount acc3 = new BankAccount("ACC1003", "Karthik Verma", 12000.00, "CURRENT");

        service.registerAccount(acc1);
        service.registerAccount(acc2);
        service.registerAccount(acc3);

        System.out.println("=== Accounts Created (Chained Constructors) ===");
        System.out.println("Static totalAccountsCreated: " + BankAccount.getTotalAccountsCreated());
        service.getAllAccounts().forEach(System.out::println);

        System.out.println("\n=== Validated Deposit & Withdraw ===");
        service.deposit("ACC1001", 2500.00);
        System.out.println("After +2500.00 deposit to ACC1001 : " + acc1);

        // Full-balance withdrawal (verifies fix for planted `amount >= balance` bug)
        service.withdraw("ACC1001", 2500.00);
        System.out.println("After full-balance 2500.00 withdraw : " + acc1);

        service.transfer("ACC1003", "ACC1002", 3000.00);
        System.out.println("After 3000.00 transfer ACC1003 -> ACC1002:");
        System.out.println("  " + acc3);
        System.out.println("  " + acc2);

        System.out.println("\n=== Validation Guards ===");
        try {
            service.deposit("ACC1002", -100.00);
        } catch (IllegalArgumentException ex) {
            System.out.println("Negative deposit rejected : " + ex.getMessage());
        }
        try {
            service.withdraw("ACC1002", 99999.00);
        } catch (IllegalArgumentException ex) {
            System.out.println("Overdraft withdraw rejected: " + ex.getMessage());
        }

        System.out.println("\n=== equals() & hashCode() Check ===");
        BankAccount duplicateRef = new BankAccount("ACC1002", "Diya Nair (Duplicate Check)", 10.00);
        System.out.println("acc2.equals(duplicateRef)      : " + acc2.equals(duplicateRef));
        System.out.println("Same hashCode                  : " + (acc2.hashCode() == duplicateRef.hashCode()));
        Set<BankAccount> uniqueAccounts = new HashSet<>(service.getAllAccounts());
        uniqueAccounts.add(duplicateRef);
        System.out.println("HashSet size after adding dup  : " + uniqueAccounts.size());
    }
}

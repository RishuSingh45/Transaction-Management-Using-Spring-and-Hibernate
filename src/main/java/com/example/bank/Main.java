package com.example.bank;

import com.example.bank.config.AppConfig;
import com.example.bank.model.Account;
import com.example.bank.service.AccountService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;

public class Main {

    // This is the main entry point for the application
    public static void main(String[] args) {

        // 1. Start the Spring Application Context
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // 2. Get the AccountService bean from Spring
        AccountService accountService = context.getBean(AccountService.class);

        // --- Now we run the tests ---

        System.out.println("\n--- CREATING ACCOUNTS ---");
        accountService.createAccount("Alice", new BigDecimal("1000.00"));
        accountService.createAccount("Bob", new BigDecimal("500.00"));

        printStatus(accountService);

        // --- TEST 1: Successful Transfer ---
        System.out.println("\n--- TEST 1: Transfer $100 from Alice (1) to Bob (2) [SUCCESS] ---");
        try {
            accountService.transferMoney(1L, 2L, new BigDecimal("100.00"));
            System.out.println("SUCCESS: Transfer complete.");
        } catch (Exception e) {
            System.out.println("FAILURE: " + e.getMessage());
        }
        printStatus(accountService); // Alice = 900, Bob = 600

        // --- TEST 2: Failed Transfer (Insufficient Funds) ---
        System.out.println("\n--- TEST 2: Transfer $10,000 from Alice (1) to Bob (2) [FAIL] ---");
        try {
            accountService.transferMoney(1L, 2L, new BigDecimal("10000.00"));
            System.out.println("SUCCESS: Transfer complete.");
        } catch (Exception e) {
            System.out.println("FAILURE: " + e.getMessage());
            System.out.println("ROLLBACK: Transaction was rolled back.");
        }
        printStatus(accountService); // Balances should be UNCHANGED (Alice = 900, Bob = 600)

        // --- TEST 3: Failed Transfer (Simulated Crash) ---
        System.out.println("\n--- TEST 3: Transfer $50 from Alice (1) to Bob (2) [SIMULATE CRASH] ---");
        try {
            accountService.transferMoneyAndSimulateCrash(1L, 2L, new BigDecimal("50.00"));
            System.out.println("SUCCESS: Transfer complete.");
        } catch (Exception e) {
            System.out.println("FAILURE: " + e.getMessage());
            System.out.println("ROLLBACK: Transaction was rolled back.");
        }
        printStatus(accountService); // Balances should be UNCHANGED (Alice = 900, Bob = 600)
    }

    /**
     * A helper method to print the status of the accounts.
     * It needs the service to fetch the accounts.
     */
    public static void printStatus(AccountService service) {
        try {
            // We ask the service to get the accounts
            System.out.println("STATUS: " + service.getAccountById(1L));
            System.out.println("STATUS: " + service.getAccountById(2L));
        } catch (Exception e) {
            System.out.println("Could not get accounts. Did you add `getAccountById` to the service?");
            System.out.println(e.getMessage());
        }
    }
}
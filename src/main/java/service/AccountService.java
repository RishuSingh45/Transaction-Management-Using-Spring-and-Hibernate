package com.example.bank.service; // <-- Corrected package

import com.example.bank.model.Account;
import java.math.BigDecimal;
import java.util.List;

public interface AccountService {
    void createAccount(String ownerName, BigDecimal balance);
    List<Account> getAllAccounts();

    // This is our key method
    void transferMoney(Long fromAccountId, Long toAccountId, BigDecimal amount);

    // A helper to demonstrate rollback
    void transferMoneyAndSimulateCrash(Long fromAccountId, Long toAccountId, BigDecimal amount);

    // --- ADD THIS LINE ---
    // This is needed for the Main class to print the status
    Account getAccountById(Long id);
    // --- END OF ADDED LINE ---
}


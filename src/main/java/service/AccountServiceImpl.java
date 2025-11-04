package service;

import com.example.bank.dao.AccountDao;
import com.example.bank.model.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Import this!

import java.math.BigDecimal;
import java.util.List;

@Service // Marks this as a Spring bean for business logic
public class AccountServiceImpl implements AccountService {

    @Autowired // Spring injects our DAO
    private AccountDao accountDao;

    @Override
    @Transactional // Manages a transaction for this *entire* method
    public void createAccount(String ownerName, BigDecimal balance) {
        accountDao.createAccount(new Account(ownerName, balance));
    }

    @Override
    @Transactional(readOnly = true) // A read-only transaction is more efficient
    public List<Account> getAllAccounts() {
        // We didn't implement this in the DAO for simplicity
        return null;
    }

    // --- THIS IS THE NEW METHOD YOU ADDED ---
    @Override
    @Transactional(readOnly = true)
    public Account getAccountById(Long id) {
        // We just pass the call down to the DAO
        return accountDao.getAccountById(id);
    }
    // --- END OF NEW METHOD ---

    @Override
    @Transactional // THIS IS THE KEY!
    public void transferMoney(Long fromAccountId, Long toAccountId, BigDecimal amount) {
        // 1. Get both accounts
        Account fromAccount = accountDao.getAccountById(fromAccountId);
        Account toAccount = accountDao.getAccountById(toAccountId);

        // 2. Check for sufficient funds
        if (fromAccount.getBalance().compareTo(amount) < 0) {
            // Not enough money. Throw an exception.
            // Spring will catch this and roll back the transaction.
            throw new RuntimeException("Insufficient funds in account " + fromAccountId);
        }

        // 3. Perform the debit
        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));

        // 4. Perform the credit
        toAccount.setBalance(toAccount.getBalance().add(amount));

        // 5. Save changes to the database
        accountDao.updateAccount(fromAccount);
        accountDao.updateAccount(toAccount);

        // 6. If the method finishes here, Spring commits the transaction.
        // Both updates become permanent.
    }

    @Override
    @Transactional
    public void transferMoneyAndSimulateCrash(Long fromAccountId, Long toAccountId, BigDecimal amount) {
        // --- This part is IDENTICAL to the method above ---
        Account fromAccount = accountDao.getAccountById(fromAccountId);
        Account toAccount = accountDao.getAccountById(toAccountId);

        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds in account " + fromAccountId);
        }

        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));

        accountDao.updateAccount(fromAccount);
        accountDao.updateAccount(toAccount);

        // --- SIMULATED CRASH ---
        // We updated the objects, but *before* the commit, we throw an error.
        // Spring will catch this and ROLL BACK the update changes.
        // The money will be returned to the 'fromAccount'.
        System.out.println("!!! SIMULATING A CRASH AFTER DEBIT/CREDIT, BEFORE COMMIT !!!");
        throw new RuntimeException("Simulated system crash!");
    }
}


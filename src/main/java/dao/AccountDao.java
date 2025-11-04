package dao;

import com.example.bank.model.Account;

public interface AccountDao {
    void createAccount(Account account);
    Account getAccountById(Long id);
    void updateAccount(Account account);
}

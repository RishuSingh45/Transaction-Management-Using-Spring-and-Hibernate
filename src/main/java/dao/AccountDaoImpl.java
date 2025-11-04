package dao;

import com.example.bank.model.Account;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository // Marks this as a Spring bean for data access
public class AccountDaoImpl implements AccountDao {

    @Autowired // Spring injects the SessionFactory from AppConfig
    private SessionFactory sessionFactory;

    @Override
    public void createAccount(Account account) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(account);
    }

    @Override
    public Account getAccountById(Long id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Account.class, id);
    }

    @Override
    public void updateAccount(Account account) {
        Session session = sessionFactory.getCurrentSession();
        // merge() is safer than update() as it handles detached entities
        session.merge(account);
    }
}

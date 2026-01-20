package module20.repository;

import module20.model.Account;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class AccountRepository {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public void save(Account account) {
        Session session = sessionFactory.openSession();
        Transaction trans = session.beginTransaction();

        session.save(account);
        session.flush();
        trans.commit();
        session.close();
    }


    public Account get(Long id) {
        Session session = sessionFactory.openSession();
        Account account = null;
            account = session.get(Account.class, id);
            session.close();
        return account;
    }

    public boolean delete(Long id) {
        boolean isDeleted = false;
        Session session = sessionFactory.openSession();
        Transaction trans = null;
            trans = session.beginTransaction();
            Account account = session.get(Account.class, id);
            if (account != null) {
                session.delete(account);
                isDeleted = true;
            }
            trans.commit();
            session.close();
        return isDeleted;
    }
}

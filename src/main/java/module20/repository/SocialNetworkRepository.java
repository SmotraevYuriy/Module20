package module20.repository;

import module20.model.SocialNetwork;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class SocialNetworkRepository {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public void save(SocialNetwork socialNetwork) {
        Session session = sessionFactory.openSession();
        Transaction trans = session.beginTransaction();

        session.save(socialNetwork);
        session.flush();
        trans.commit();
        session.close();
    }


    public SocialNetwork get(Long id) {
        Session session = sessionFactory.openSession();
        SocialNetwork socialNetwork = null;
        socialNetwork = session.get(SocialNetwork.class, id);
        session.close();
        return socialNetwork;
    }

    public boolean delete(Long id) {
        boolean isDeleted = false;
        Session session = sessionFactory.openSession();
        Transaction trans = null;
        trans = session.beginTransaction();
        SocialNetwork socialNetwork = session.get(SocialNetwork.class, id);
        if (socialNetwork != null) {
            session.delete(socialNetwork);
            isDeleted = true;
        }
        trans.commit();
        session.close();
        return isDeleted;
    }
}

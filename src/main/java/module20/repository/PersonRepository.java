package module20.repository;

import module20.model.Person;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class PersonRepository {


    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public void save(Person person) {
        Session session = sessionFactory.openSession();
        Transaction trans = session.beginTransaction();

        session.save(person);
        session.flush();
        trans.commit();
        session.close();
    }


    public Person get(Long id) {
        Session session = sessionFactory.openSession();
        Person person = null;
        person = session.get(Person.class, id);
        session.close();
        return person;
    }

    public boolean delete(Long id) {
        boolean isDeleted = false;
        Session session = sessionFactory.openSession();
        Transaction trans = null;
        trans = session.beginTransaction();
        Person person = session.get(Person.class, id);
        if (person != null) {
            session.delete(person);
            isDeleted = true;
        }
        trans.commit();
        session.close();
        return isDeleted;
    }
}

package module20.service;

import module20.model.Person;

public interface PersonService {

    void createPerson(Person person);
    boolean deletePerson(Long id);
    Person getPerson(Long id);
}

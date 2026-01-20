package module20.service;

import module20.model.Person;
import module20.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonServiceImpl implements PersonService {

    @Autowired
    private PersonRepository personRepository;

    @Override
    public void createPerson(Person person) {
        personRepository.save(person);
    }

    @Override
    public boolean deletePerson(Long id) {
        return personRepository.delete(id);
    }

    @Override
    public Person getPerson(Long id) {
        return personRepository.get(id);
    }
}

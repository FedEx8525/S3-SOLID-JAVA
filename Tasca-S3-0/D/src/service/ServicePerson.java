package service;

import module.Person;
import repository.UserRepository;

public class ServicePerson {

    private final UserRepository repository;

    public ServicePerson(UserRepository repository) {
        this.repository = repository;
    }

    public void savePerson(Person person) {
        repository.save(person);
    }

}
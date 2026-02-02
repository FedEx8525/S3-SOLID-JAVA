package main;

import infrastructure.MySql;
import module.Person;
import repository.UserRepository;
import service.ServicePerson;

public class Main {
    public static void main(String[] args) {
        Person person;

        person = new Person();
        person.setName("Federico");

        UserRepository repository = new MySql();

        ServicePerson service = new ServicePerson(repository);

        service.savePerson(person);
    }
}

package infrastructure;

import module.Person;
import repository.UserRepository;

public class MySql implements UserRepository {

   @Override
    public void save(Person person) {
        System.out.println("Saving " + person.getName() + " in MySQL database.");
    }

}
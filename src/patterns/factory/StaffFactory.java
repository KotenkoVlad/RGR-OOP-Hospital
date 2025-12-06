package patterns.factory;

import model.Person;

public interface StaffFactory {
    Person createPerson(String name, int age, Object extraData);
}

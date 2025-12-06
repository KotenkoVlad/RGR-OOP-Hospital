package patterns.factory;

import model.Doctor;
import model.Person;

public class DoctorFactory implements StaffFactory {
    @Override
    public Person createPerson(String name, int age, Object extraData) {
        return new Doctor(name, age, (Double) extraData);
        }
    }

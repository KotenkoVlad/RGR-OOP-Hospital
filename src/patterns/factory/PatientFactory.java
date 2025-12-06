package patterns.factory;

import model.Patient;
import model.Person;
import patterns.strategy.RegularCostStrategy;
import patterns.strategy.StudentCostStrategy;

public class PatientFactory implements StaffFactory {
    @Override
    public Person createPerson(String name, int age, Object extraData) {
        boolean isStudent = (Boolean) extraData;

        if (isStudent) {
            return new Patient(name, age, new StudentCostStrategy());
        } else {
            return new Patient(name, age, new RegularCostStrategy());
        }
    }
}

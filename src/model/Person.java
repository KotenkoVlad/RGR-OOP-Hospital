package model;
import exceptions.ValidationException;

public abstract class Person {
    private String name;
    private int age;

    private static final int MIN_AGE = 0;
    private static final int MAX_AGE = 100;

    public Person(String name, int age) {
        setName(name);
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null) {
            throw new ValidationException("Ім'я не може бути пустим!");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new ValidationException("Вік має бути від " + MIN_AGE + " до " + MAX_AGE);
        }
        this.age = age;
    }

    public abstract void doWork();
}
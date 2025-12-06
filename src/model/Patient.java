package model;


import patterns.strategy.CostStrategy;

public class Patient extends Person {
    private final CostStrategy costStrategy;

    public Patient(String name, int age, CostStrategy costStrategy) {
        super(name, age);
        this.costStrategy = costStrategy;
    }

    public CostStrategy getCostStrategy() {
        return costStrategy;
    }

    @Override
    public void doWork() {
        System.out.println("Пацієнт " + getName() + " очікує на прийом.");
    }
}
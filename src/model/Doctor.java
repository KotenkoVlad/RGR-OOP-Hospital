package model;

public class Doctor extends Person {
    private final double consultationFee;

    public Doctor(String name, int age, double consultationFee) {
        super(name, age);
        this.consultationFee = consultationFee;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public void doWork() {
        System.out.println("Лікар " + getName() + " проводить огляд пацієнтів.");
    }
}
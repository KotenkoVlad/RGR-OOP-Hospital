package model;

public class Appointment {
    private final Doctor doctor;
    private final Patient patient;
    private final String date;
    private AppointmentStatus status;

    public Appointment(Doctor doctor, Patient patient, String date) {
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.status = AppointmentStatus.NEW;
    }


    public double calculateCost() {
        return patient.getCostStrategy().calculate(doctor.getConsultationFee());
    }

    public void finish() {
        this.status = AppointmentStatus.COMPLETED;
    }

    @Override
    public String toString() {
        return "Запис [" + status + "] | Дата: " + date +
                " | Лікар: " + doctor.getName() +
                " | Вартість: " + calculateCost();
    }
}
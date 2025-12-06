package model;

import patterns.proxy.IHospital;

import java.util.ArrayList;
import java.util.List;

public class Hospital implements IHospital {
    private static Hospital instance;
    private final List<Appointment> appointments = new ArrayList<>();

    private Hospital() {
        System.out.println("База даних ініціалізована.");
    }

    public static Hospital getInstance() {
        if (instance == null) instance = new Hospital();
        return instance;
    }

    @Override
    public Appointment createAppointment(Doctor doc, Patient pat, String date) {
        Appointment newApp = new Appointment(doc, pat, date);
        appointments.add(newApp);
        System.out.println("Система: Запис створено успішно.");
        return newApp;
    }

    public void printJournal() {
        for (Appointment a : appointments) System.out.println(a);
    }
}
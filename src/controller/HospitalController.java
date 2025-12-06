package controller;

import exceptions.HospitalException;
import model.Appointment;
import model.Doctor;
import model.Patient;
import patterns.proxy.IHospital;

public class HospitalController {
    private IHospital hospital;

    public HospitalController(IHospital hospital) {
        this.hospital = hospital;
    }
    public Appointment registerVisit(Doctor doc, Patient pat, String date) {
        try {
            return hospital.createAppointment(doc, pat, date);
        } catch (HospitalException e) {
            System.err.println("Контролер: Помилка операції - " + e.getMessage());
            return null;
        }
    }
}
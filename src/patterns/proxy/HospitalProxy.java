package patterns.proxy;

import model.Appointment;
import model.Doctor;
import model.Hospital;
import model.Patient;

public class HospitalProxy implements IHospital {
    private final Hospital realHospital;
    private final String password;

    public HospitalProxy(String password) {
        this.password = password;
        this.realHospital = Hospital.getInstance();
    }

    @Override
    public Appointment createAppointment(Doctor doc, Patient pat, String date) {
        if ("admin123".equals(password)) {
            System.out.println("Proxy: Пароль вірний. Доступ дозволено.");
            return realHospital.createAppointment(doc, pat, date);
        } else {
            System.out.println("Proxy: Невірний пароль. Доступ заборонено.");
            return null;
        }
    }
}

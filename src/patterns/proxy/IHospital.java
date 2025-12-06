package patterns.proxy;

import model.Appointment;
import model.Doctor;
import model.Patient;

public interface IHospital {
    Appointment createAppointment(Doctor doc, Patient pat, String date);
}

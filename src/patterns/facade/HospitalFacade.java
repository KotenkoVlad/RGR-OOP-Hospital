package patterns.facade;

import model.Appointment;
import model.Doctor;
import model.Patient;
import patterns.factory.DoctorFactory;
import patterns.factory.PatientFactory;
import patterns.factory.StaffFactory;
import patterns.proxy.HospitalProxy;
import patterns.proxy.IHospital;

public class HospitalFacade {
    private final StaffFactory docFactory = new DoctorFactory();
    private final StaffFactory patFactory = new PatientFactory();

    public void runDemo() {
        System.out.println("=== ЗАПУСК ЧЕРЕЗ FACADE ===");

        Doctor doc = (Doctor) docFactory.createPerson("Владислав Володимирович", 50, 200.0);
        Patient pat = (Patient) patFactory.createPerson("Артур Студент", 20, true); // true = StudentStrategy

        System.out.println("\n--- 1. Тест Proxy (Невірний пароль) ---");
        IHospital secureHospital = new HospitalProxy("12345"); // Невірний пароль
        secureHospital.createAppointment(doc, pat, "Сьогодні");

        System.out.println("\n--- 2. Тест Proxy (Вірний пароль 'admin123') ---");
        secureHospital = new HospitalProxy("admin123");
        Appointment app = secureHospital.createAppointment(doc, pat, "05.12.2025");

        if (app != null) {
            System.out.println("\n--- 3. Перевірка State та Strategy ---");
            System.out.println(app);

            app.finish();
            System.out.println("Після завершення: " + app);
        }
    }
}

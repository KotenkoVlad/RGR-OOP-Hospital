import exceptions.HospitalException;
import patterns.facade.HospitalFacade;

public class Main {
    public static void main(String[] args) {
        System.out.println("-----Запуск системи лікарня-----");

        try {
            HospitalFacade facade = new HospitalFacade();
            facade.runDemo();
        } catch (HospitalException e) {
            System.err.println("\n Критична помилка системи: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("\n Невідома помилка: " + e.getMessage());
        } finally {
            System.out.println("\n-----Робота системи завершена-----");
        }
    }
}
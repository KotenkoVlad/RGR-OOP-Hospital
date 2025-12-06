package exceptions;

public class ValidationException extends HospitalException {
    public ValidationException(String message) {
        super("Помилка валідації: " + message);
    }
}

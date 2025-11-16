package quiz_3.models;

public class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super("From Negative Number Exception: " + message);
    }
}
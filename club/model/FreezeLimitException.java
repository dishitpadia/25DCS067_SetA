package club.model;

public class FreezeLimitException extends RuntimeException {
    public FreezeLimitException(String message) {
        super(message);
    }
}

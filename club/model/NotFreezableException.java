package club.model;

public class NotFreezableException extends RuntimeException {
    public NotFreezableException(String message) {
        super(message);
    }
}
package club.model;

public class MonthsInvalidException extends RuntimeException{
    MonthsInvalidException(String message) {
        super(message);
    }
}

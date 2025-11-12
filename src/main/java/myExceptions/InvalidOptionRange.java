package myExceptions;

public class InvalidOptionRange extends RuntimeException {
    public InvalidOptionRange() {
        super();
    }

    public InvalidOptionRange(String message) {
        super(message);
    }
}

package Exception;

public class InvalidParkingDurationException extends RuntimeException {
    public InvalidParkingDurationException(String message) {
        super(message);
    }
}

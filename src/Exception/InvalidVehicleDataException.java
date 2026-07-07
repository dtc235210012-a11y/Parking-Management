package Exception;

public class InvalidVehicleDataException extends RuntimeException {
    public InvalidVehicleDataException(String message) {
        super(message);
    }
}

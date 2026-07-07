package Exception;

public class ParkingSlotFullException extends RuntimeException {

    public ParkingSlotFullException(String message) {
        super(message);
    }
}
package Model;

public class Motorbike extends  Vehicle {

    public Motorbike(String licensePlate, String vehicleType, String id)
    {
        super(licensePlate, vehicleType, id);
    }

    @Override
    public double calculateFee(long durationHours) {
        return 2000* durationHours;
    }
}

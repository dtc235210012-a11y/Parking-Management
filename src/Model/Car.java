package Model;

public class Car extends Vehicle {
    private String size;
    public void setSize(String size) {
        this.size = size;
    }

    public String getSize() {
        return size;
    }
    public Car(String licensePlate, String vehicleType, String id, String size)
    {
        super(licensePlate, vehicleType, id);
        this.size = size;
    }

    @Override
    public double calculateFee(long durationHours)
    {
        return 3000 * durationHours;
    }
}

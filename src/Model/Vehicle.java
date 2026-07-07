package Model;

public abstract class Vehicle {
    private String licensePlate;
    private String vehicleType;
    private String id;

    protected Vehicle() {}

    protected Vehicle(String licensePlate, String vehicleType, String id) {
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
        this.id = id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {

        this.licensePlate = licensePlate;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    public abstract double calculateFee(long durationHours);

}
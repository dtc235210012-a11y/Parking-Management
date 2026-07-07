package Model;

public class ParkingSlot {

    private String slotId;
    private boolean isOccupied;
    private Vehicle vehicle;

    public ParkingSlot(String slotId) {
        this.slotId = slotId;
        this.isOccupied = false;
        this.vehicle = null;
    }

    public void SetSlotId(String slotId) {
        this.slotId = slotId;
    }

    public String GetSlotId() {
        return slotId;
    }

    public void SetOccupied(boolean occupied) {
        this.isOccupied = occupied;
    }

    public boolean IsOccupied() {
        return isOccupied;
    }

    public void SetVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Vehicle GetVehicle() {
        return vehicle;
    }
}
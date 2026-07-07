package Services;

import Model.Vehicle;

import java.util.List;

public interface IVehicleService {

    void addVehicle(Vehicle vehicle);

    void updateVehicle(String id, Vehicle vehicle);

    void deleteVehicle(String id);

    Vehicle findVehicleById(String id);

    List<Vehicle> getAllVehicles();
    Vehicle findVehicleByLicensePlate(
            String licensePlate);
}
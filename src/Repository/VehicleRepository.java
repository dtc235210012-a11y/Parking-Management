package Repository;

import Exception.VehicleNotFoundException;
import Model.Vehicle;

public class VehicleRepository
        extends GenericRepository<Vehicle> {

    @Override
    public Vehicle findById(String id) {

        for (Vehicle vehicle : items) {

            if (vehicle.getId().equals(id)) {
                return vehicle;
            }
        }

        throw new VehicleNotFoundException(
                "Vehicle ID " + id + " not found!"
        );
    }

    @Override
    public void delete(String id) {

        Vehicle vehicle = findById(id);
        items.remove(vehicle);
    }

    @Override
    public void update(String id, Vehicle newVehicle) {

        Vehicle vehicle = findById(id);

        vehicle.setLicensePlate(
                newVehicle.getLicensePlate());

        vehicle.setVehicleType(
                newVehicle.getVehicleType());
    }
}
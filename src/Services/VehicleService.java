package Services;

import Exception.DuplicateVehicleException;
import Model.Vehicle;
import Repository.VehicleRepository;
import  Exception.VehicleNotFoundException;

import java.util.List;

public class VehicleService
        implements IVehicleService {

    private VehicleRepository vehicleRepository;

    public VehicleService(
            VehicleRepository vehicleRepository) {

        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public void addVehicle(Vehicle vehicle) {

        for (Vehicle v : vehicleRepository.findAll()) {

            if (v.getLicensePlate()
                    .equalsIgnoreCase(
                            vehicle.getLicensePlate())) {

                throw new DuplicateVehicleException(
                        "Vehicle already exists!"
                );
            }
        }

        vehicleRepository.add(vehicle);
    }

    @Override
    public void updateVehicle(
            String id,
            Vehicle vehicle) {

        vehicleRepository.update(id, vehicle);
    }

    @Override
    public void deleteVehicle(String id) {

        vehicleRepository.delete(id);
    }

    @Override
    public Vehicle findVehicleById(String id) {

        return vehicleRepository.findById(id);
    }

    @Override
    public List<Vehicle> getAllVehicles() {

        return vehicleRepository.findAll();
    }
    @Override
    public Vehicle findVehicleByLicensePlate(
            String licensePlate) {

        for (Vehicle vehicle :
                vehicleRepository.findAll()) {

            if (vehicle.getLicensePlate()
                    .equalsIgnoreCase(
                            licensePlate)) {

                return vehicle;
            }
        }

        throw new VehicleNotFoundException(
                "Vehicle not found!");
    }
}
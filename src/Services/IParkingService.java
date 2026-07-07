package Services;

import Model.Vehicle;

public interface IParkingService {

    void checkIn(Vehicle vehicle);

    double checkOut(String licensePlate);

    void showAvailableSlots();
    void showOccupiedSlots();
    void showParkingTickets();
    double getTotalRevenue();
}
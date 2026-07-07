package Services;

import Exception.ParkingSlotFullException;
import Exception.VehicleNotFoundException;
import Model.ParkingSlot;
import Model.ParkingTicket;
import Model.Vehicle;
import Repository.ParkingSlotRepository;
import Repository.ParkingTicketRepository;
import Repository.VehicleRepository;

public class ParkingService implements IParkingService {

    private final ParkingSlotRepository slotRepository;
    private final VehicleRepository vehicleRepository;
    private final ParkingTicketRepository ticketRepository;
    private double totalRevenue = 0;

    public ParkingService(
            ParkingSlotRepository slotRepository,
            VehicleRepository vehicleRepository,
            ParkingTicketRepository ticketRepository) {

        this.slotRepository = slotRepository;
        this.vehicleRepository = vehicleRepository;
        this.ticketRepository = ticketRepository;
    }

    @Override
    public void checkIn(Vehicle vehicle) {

        ParkingSlot emptySlot = null;

        for (ParkingSlot slot : slotRepository.findAll()) {

            if (!slot.IsOccupied()) {

                emptySlot = slot;
                break;
            }
        }

        if (emptySlot == null) {

            throw new ParkingSlotFullException(
                    "Parking lot is full!");
        }

        emptySlot.SetOccupied(true);
        emptySlot.SetVehicle(vehicle);

        ParkingTicket ticket =
                new ParkingTicket(
                        "T" + System.currentTimeMillis(),
                        vehicle,
                        System.currentTimeMillis());

        ticketRepository.add(ticket);

        System.out.println(
                "Check In Success! Ticket ID: "
                        + ticket.getTicketId());
    }

    @Override
    public double checkOut(String licensePlate) {

        ParkingTicket ticket = null;

        for (ParkingTicket t :
                ticketRepository.findAll()) {

            if (t.getVehicle()
                    .getLicensePlate()
                    .equalsIgnoreCase(
                            licensePlate)) {

                ticket = t;
                break;
            }
        }

        if (ticket == null) {

            throw new VehicleNotFoundException(
                    "Vehicle not found in parking lot!");
        }

        ticket.setCheckOutTime(
                System.currentTimeMillis());

        long hours =
                ticket.getParkingHours();

        if (hours <= 0) {
            hours = 1;
        }

        double fee =
                ticket.getVehicle()
                        .calculateFee(hours);

        for (ParkingSlot slot :
                slotRepository.findAll()) {

            if (slot.GetVehicle() != null &&
                    slot.GetVehicle()
                            .getLicensePlate()
                            .equalsIgnoreCase(
                                    licensePlate)) {

                slot.SetOccupied(false);
                slot.SetVehicle(null);
                break;
            }
        }

        totalRevenue += fee;

        ticketRepository.delete(
                ticket.getTicketId());

        return fee;

    }

    @Override
    public void showAvailableSlots() {

        System.out.println(
                "\n===== AVAILABLE SLOTS =====");

        boolean found = false;

        for (ParkingSlot slot :
                slotRepository.findAll()) {

            if (!slot.IsOccupied()) {

                System.out.println(
                        slot.GetSlotId());

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "No available slots.");
        }
    }
    @Override
    public void showOccupiedSlots() {

        System.out.println(
                "\n===== OCCUPIED SLOTS =====");

        for (ParkingSlot slot :
                slotRepository.findAll()) {

            if (slot.IsOccupied()) {

                System.out.println(
                        slot.GetSlotId()
                                + " -> "
                                + slot.GetVehicle()
                                .getLicensePlate());
            }
        }
    }
    @Override
    public void showParkingTickets() {

        System.out.println(
                "\n===== PARKING TICKETS =====");

        for (ParkingTicket ticket :
                ticketRepository.findAll()) {

            System.out.println(
                    ticket.getTicketId()
                            + " | "
                            + ticket.getVehicle()
                            .getLicensePlate()
                            + " | "
                            + ticket.getCheckInTime());
        }
    }
    @Override
    public double getTotalRevenue() {

        return totalRevenue;
    }

}
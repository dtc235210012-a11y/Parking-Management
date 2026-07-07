package UI;

import Model.Car;
import Model.Motorbike;
import Model.ParkingSlot;
import Model.Vehicle;

import Repository.ParkingSlotRepository;
import Repository.ParkingTicketRepository;
import Repository.VehicleRepository;

import Services.IParkingService;
import Services.IVehicleService;
import Services.ParkingService;
import Services.VehicleService;

import java.util.Scanner;

public class ParkingConsoleUI {

    private Scanner scanner;
    private IVehicleService vehicleService;
    private IParkingService parkingService;

    public ParkingConsoleUI() {
        scanner = new Scanner(System.in);
        VehicleRepository vehicleRepository = new VehicleRepository();
        ParkingSlotRepository slotRepository = new ParkingSlotRepository();
        ParkingTicketRepository ticketRepository = new ParkingTicketRepository();

        slotRepository.add(new ParkingSlot("A01"));
        slotRepository.add(new ParkingSlot("A02"));
        slotRepository.add(new ParkingSlot("A03"));
        slotRepository.add(new ParkingSlot("B01"));
        slotRepository.add(new ParkingSlot("B02"));

        vehicleService = new VehicleService(vehicleRepository);
        parkingService = new ParkingService(slotRepository, vehicleRepository, ticketRepository);
    }

    public void start() {
        int choice = -1;

        do {
            showMenu();

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1: addCar(); break;
                    case 2: addMotorbike(); break;
                    case 3: showVehicles(); break;
                    case 4: deleteVehicle(); break;
                    case 5: checkIn(); break;
                    case 6: checkOut(); break;
                    case 7: parkingService.showAvailableSlots(); break;
                    case 8: searchVehicle(); break;
                    case 9: updateVehicle(); break;
                    case 10: showRevenue(); break;
                    case 0:
                        System.out.println("Exit Program...");
                        break;
                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Vui lòng nhập một số hợp lệ từ Menu!");
                choice = -1;
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }

            // Dừng màn hình chờ người dùng đọc kết quả trước khi load lại Menu
            if (choice != 0) {
                System.out.println("\n[Nhấn Enter để tiếp tục...]");
                scanner.nextLine();
            }

        } while (choice != 0);
    }

    private void showMenu() {
        System.out.println("\n===== PARKING MANAGEMENT =====");
        System.out.println("1. Add Car");
        System.out.println("2. Add Motorbike");
        System.out.println("3. Show Vehicles");
        System.out.println("4. Delete Vehicle");
        System.out.println("5. Check In");
        System.out.println("6. Check Out");
        System.out.println("7. Show Available Slots");
        System.out.println("8. Search Vehicle");
        System.out.println("9. Update Vehicle");
        System.out.println("10. Show Revenue");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");

        // Đẩy text ra màn hình ngay lập tức, khắc phục lỗi đợi Enter mới hiện
        System.out.flush();
    }

    private void addCar() {
        System.out.print("Vehicle ID: ");
        String id = scanner.nextLine();
        System.out.print("License Plate: ");
        String plate = scanner.nextLine();
        System.out.print("Size: ");
        String size = scanner.nextLine();

        Vehicle car = new Car(plate, "Car", id, size);
        vehicleService.addVehicle(car);
        System.out.println("Car Added!");
    }

    private void addMotorbike() {
        System.out.print("Vehicle ID: ");
        String id = scanner.nextLine();
        System.out.print("License Plate: ");
        String plate = scanner.nextLine();

        Vehicle bike = new Motorbike(plate, "Motorbike", id);
        vehicleService.addVehicle(bike);
        System.out.println("Motorbike Added!");
    }

    private void showVehicles() {
        System.out.println("\n===== VEHICLE LIST =====");
        for (Vehicle v : vehicleService.getAllVehicles()) {
            System.out.println("ID: " + v.getId()
                    + " | Plate: " + v.getLicensePlate()
                    + " | Type: " + v.getVehicleType());
        }
    }

    private void deleteVehicle() {
        System.out.print("Vehicle ID: ");
        String id = scanner.nextLine();
        vehicleService.deleteVehicle(id);
        System.out.println("Deleted Successfully!");
    }

    private void checkIn() {
        System.out.print("Vehicle ID: ");
        String id = scanner.nextLine();
        Vehicle vehicle = vehicleService.findVehicleById(id);
        parkingService.checkIn(vehicle);
        // Đã xóa dòng "Check In Successful!" ở đây vì Service đã in rồi
    }

    private void checkOut() {
        System.out.print("License Plate: ");
        String plate = scanner.nextLine();
        double fee = parkingService.checkOut(plate);
        System.out.println("Parking Fee = " + fee + " VND");
    }

    private void searchVehicle() {
        System.out.print("License Plate: ");
        String plate = scanner.nextLine();
        Vehicle vehicle = vehicleService.findVehicleByLicensePlate(plate);
        System.out.println(vehicle.getId()
                + " | " + vehicle.getLicensePlate()
                + " | " + vehicle.getVehicleType());
    }

    private void updateVehicle() {
        System.out.print("Vehicle ID: ");
        String id = scanner.nextLine();
        Vehicle oldVehicle = vehicleService.findVehicleById(id);

        System.out.print("New License Plate: ");
        String plate = scanner.nextLine();
        oldVehicle.setLicensePlate(plate);

        vehicleService.updateVehicle(id, oldVehicle);
        System.out.println("Updated Successfully!");
    }

    private void showRevenue() {
        System.out.println("Total Revenue: " + parkingService.getTotalRevenue() + " VND");
    }
}
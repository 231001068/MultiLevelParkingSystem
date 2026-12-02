package manager;

import enums.VehicleType;
import service.ParkingService;

import java.util.Scanner;

public class ParkingManager {

    private final ParkingService parkingService = new ParkingService();
    private final Scanner sc = new Scanner(System.in);

    public void start() {
        System.out.println("<<<<<PARK PILOT MANAGEMENT SYSTEM>>>>");

        System.out.print("Enter Number of Floors : ");
        int floors = sc.nextInt();

        System.out.print("Bike Slots Per Floor   : ");
        int bikeSlots = sc.nextInt();

        System.out.print("Car Slots Per Floor    : ");
        int carSlots = sc.nextInt();

        System.out.print("EV Slots Per Floor     : ");
        int evSlots = sc.nextInt();

        System.out.print("Truck Slots Per Floor  : ");
        int truckSlots = sc.nextInt();

        parkingService.initializeParking(
                floors,
                bikeSlots,
                carSlots,
                evSlots,
                truckSlots
        );

        menu();
    }

    private void menu() {

        while (true) {
            System.out.println("<<<<<PARK PILOT MENU>>>>>");
            System.out.println("1.  Park Vehicle");
            System.out.println("2.  Exit Vehicle");
            System.out.println("3.  Reserve Slot");
            System.out.println("4.  Confirm Reservation");
            System.out.println("5.  View Parking Structure");
            System.out.println("6.  View Available Slots");
            System.out.println("7.  View Occupied Slots");
            System.out.println("8.  View Reserved Vehicles");
            System.out.println("9.  View Waiting Queue");
            System.out.println("10. View Active Tickets");
            System.out.println("11. Search Vehicle");
            System.out.println("12. View Revenue");
            System.out.println("13. Dashboard");
            System.out.println("14. Exit");

            System.out.print("\nEnter Choice : ");

            try {

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        parkVehicle();
                        break;

                    case 2:
                        exitVehicle();
                        break;

                    case 3:
                        reserveSlot();
                        break;

                    case 4:
                        confirmReservation();
                        break;

                    case 5:
                        parkingService.displayParkingStructure();
                        break;

                    case 6:
                        parkingService.showAvailableSlots();
                        break;

                    case 7:
                        parkingService.showOccupiedSlots();
                        break;

                    case 8:
                        parkingService.showReservedSlots();
                        break;

                    case 9:
                        parkingService.showWaitingQueue();
                        break;

                    case 10:
                        parkingService.showActiveTickets();
                        break;

                    case 11:
                        searchVehicle();
                        break;

                    case 12:
                        parkingService.showRevenue();
                        break;

                    case 13:
                        parkingService.showDashboard();
                        break;

                    case 14:
                        System.out.println("\nThank You For Using Park Pilot.");
                        return;

                    default:
                        System.out.println("Invalid Choice.");
                }

            } catch (Exception e) {

                System.out.println("Invalid Input.");

                sc.nextLine();
            }
        }
    }

    private void parkVehicle() {

        System.out.print("Enter Vehicle Number : ");
        String vehicleNumber = sc.next();

        System.out.print("Enter Vehicle Type (BIKE/CAR/EV/TRUCK): ");

        VehicleType vehicleType =
                VehicleType.valueOf(sc.next().toUpperCase());

        parkingService.parkVehicle(vehicleNumber, vehicleType);
    }

    private void exitVehicle() {

        System.out.print("Enter Ticket ID : ");

        int ticketId = sc.nextInt();

        parkingService.exitVehicle(ticketId);
    }

    private void reserveSlot() {

        System.out.print("Enter Vehicle Number : ");

        String vehicleNumber = sc.next();

        System.out.print("Enter Vehicle Type (BIKE/CAR/EV/TRUCK): ");

        VehicleType vehicleType =
                VehicleType.valueOf(sc.next().toUpperCase());

        parkingService.reserveSlot(vehicleNumber, vehicleType);
    }

    private void confirmReservation() {

        System.out.print("Enter Reservation Ticket ID : ");

        int ticketId = sc.nextInt();

        parkingService.confirmReservation(ticketId);
    }

    private void searchVehicle() {

        System.out.print("Enter Vehicle Number : ");

        String vehicleNumber = sc.next();

        parkingService.searchVehicle(vehicleNumber);
    }
}
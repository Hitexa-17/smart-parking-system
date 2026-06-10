import exceptions.CustomExceptions.InvalidTicketException;
import exceptions.CustomExceptions.SlotNotAvailableException;
import exceptions.CustomExceptions.VehicleAlreadyParkedException;
import model.Payment;
import model.ParkingTicket;
import model.Vehicle;
import model.VehicleType;
import services.IParkingService;
import services.ParkingManager;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        IParkingService manager = new ParkingManager(20);


        try (Scanner sc = new Scanner(System.in)) {

            boolean running = true;

            while (running) {
                printMenu();
                int choice = readInt(sc);

                switch (choice) {
                    case 1 -> parkVehicle(manager, sc);
                    case 2 -> removeVehicle(manager, sc);
                    case 3 -> {
                        System.out.println("\nThank you for using Smart Parking System. Goodbye!");
                        running = false;
                    }
                    default -> System.out.println("Invalid option. Please enter 1, 2, or 3.\n");
                }
            }
        }
    }



    private static void printMenu() {
        System.out.println("\n===============================");
        System.out.println("     Smart Parking System");
        System.out.println("===============================");
        System.out.println("1. Park vehicle");
        System.out.println("2. Remove vehicle (exit)");
        System.out.println("3. Exit program");
        System.out.print("Enter your choice: ");
    }


    private static void parkVehicle(IParkingService manager, Scanner sc) {
        System.out.println("\n--- Park Vehicle ---");
        System.out.println("Select vehicle type:");
        System.out.println("  1. Car     (Rs." + VehicleType.CAR.getHourlyRate()     + "/hr)");
        System.out.println("  2. Bike    (Rs." + VehicleType.BIKE.getHourlyRate()    + "/hr)");
        System.out.println("  3. Scooter (Rs." + VehicleType.SCOOTER.getHourlyRate() + "/hr)");
        System.out.println("  4. Truck   (Rs." + VehicleType.TRUCK.getHourlyRate()   + "/hr)");
        System.out.print("Enter choice: ");

        int typeChoice = readInt(sc);


        VehicleType vehicleType = switch (typeChoice) {
            case 1 -> VehicleType.CAR;
            case 2 -> VehicleType.BIKE;
            case 3 -> VehicleType.SCOOTER;
            case 4 -> VehicleType.TRUCK;
            default -> {
                System.out.println("Invalid type selected. Defaulting to CAR.");
                yield VehicleType.CAR;   // `yield` returns from a switch expression
            }
        };

        System.out.print("Enter vehicle number (e.g. MH12AB1234): ");
        String vehicleNumber = sc.next();

        try {
            Vehicle vehicle      = new Vehicle(vehicleNumber, vehicleType);
            ParkingTicket ticket = manager.park(vehicle);


            int remaining = manager.getAvailableSlotCount(vehicleType);

            System.out.println("\n  Vehicle parked successfully!");
            System.out.println("  Ticket ID  : " + ticket.getTicketId());
            System.out.println("  Slot Number: " + ticket.getAssignedSlot());
            System.out.println("  Entry Time : " + ticket.getEntryTime());
            System.out.println("  Rate       : Rs." + vehicleType.getHourlyRate() + "/hr");
            System.out.println("  Remaining " + vehicleType.getDisplayName()
                               + " slots: " + remaining);

        } catch (SlotNotAvailableException e) {

            System.out.println("\n  Sorry: " + e.getMessage());

        } catch (VehicleAlreadyParkedException e) {
            System.out.println("\n  Error: " + e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println("\n  Invalid input: " + e.getMessage());
        }
    }


    private static void removeVehicle(IParkingService manager, Scanner sc) {
        System.out.println("\n--- Remove Vehicle ---");
        System.out.print("Enter Ticket ID: ");
        int ticketId = readInt(sc);

        try {
            Payment payment = manager.exit(ticketId);


            System.out.println("\n  Vehicle removed successfully!");
            System.out.println("  Payment ID : " + payment.getPaymentId());
            System.out.println("  Amount Due : Rs." + String.format("%.2f", payment.getAmount()));
            System.out.println("  Status     : " + payment.getStatus());
            System.out.println("  Paid At    : " + payment.getPaymentTime());
            System.out.println("\n  Thank you! Have a safe journey.");

        } catch (InvalidTicketException e) {
            System.out.println("\n  Error: " + e.getMessage());
        }
    }


    private static int readInt(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}

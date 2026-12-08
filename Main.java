import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main class provides the console menu and handles user interaction.
 * Demonstrates Class & Object (Concept 1), Dependency (Concept 11),
 * and Exception Handling (Concept 12).
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RideSharingSystem system = new RideSharingSystem();
        // Dependency objects passed into system methods when needed
        NotificationService notificationService = new NotificationService();
        ReceiptPrinter receiptPrinter = new ReceiptPrinter();

        boolean running = true;

        System.out.println("=================================================");
        System.out.println("   Welcome to Ride-Sharing / Cab Booking System  ");
        System.out.println("=================================================");

        while (running) {
            printMainMenu();
            System.out.print("Enter your choice (1-8): ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        handleRegisterPassenger(scanner, system);
                        break;
                    case 2:
                        system.viewPassengerInformation();
                        break;
                    case 3:
                        system.viewAvailableVehicles();
                        break;
                    case 4:
                        handleBookRide(scanner, system, notificationService, receiptPrinter);
                        break;
                    case 5:
                        system.viewRideHistory();
                        break;
                    case 6:
                        handleViewTotalEarnings(system);
                        break;
                    case 7:
                        system.viewDrivers();
                        system.viewSystemAnalytics();
                        break;
                    case 8:
                        System.out.println("\nThank you for using Ride-Sharing System. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("[Error] Invalid choice! Please select an option between 1 and 8.");
                }
            } catch (InputMismatchException e) {
                System.out.println("[Error] Invalid input! Please enter a valid numeric option.");
                scanner.nextLine(); // Clear invalid input from buffer
            } catch (Exception e) {
                System.out.println("[Error] An unexpected error occurred: " + e.getMessage());
            }

            System.out.println(); // Blank line for readability
        }

        scanner.close();
    }

    /**
     * Displays the main menu.
     */
    private static void printMainMenu() {
        System.out.println("===== RIDE SHARING SYSTEM =====");
        System.out.println("1. Register Passenger");
        System.out.println("2. View Passenger Information");
        System.out.println("3. View Available Vehicles");
        System.out.println("4. Book a Ride");
        System.out.println("5. View Ride History");
        System.out.println("6. View Total Earnings");
        System.out.println("7. View Drivers & Unique Destinations");
        System.out.println("8. Exit");
        System.out.println("===============================");
    }

    /**
     * Handles passenger registration with custom exception handling.
     */
    private static void handleRegisterPassenger(Scanner scanner, RideSharingSystem system) {
        System.out.println("\n--- Register Passenger ---");
        try {
            System.out.print("Enter Passenger ID (e.g., P01): ");
            String id = scanner.nextLine();

            System.out.print("Enter Passenger Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Phone Number: ");
            String phone = scanner.nextLine();

            system.registerPassenger(id, name, phone);
        } catch (InvalidRideException e) {
            System.out.println("[Registration Failed] " + e.getMessage());
        }
    }

    /**
     * Handles booking a ride with promo code, payment method, and custom exception handling.
     */
    private static void handleBookRide(Scanner scanner, RideSharingSystem system,
                                       NotificationService notificationService, ReceiptPrinter receiptPrinter) {
        System.out.println("\n--- Book a Ride ---");

        if (!system.hasPassengers()) {
            System.out.println("[Notice] No passengers registered yet! Please register a passenger first (Option 1).");
            return;
        }

        try {
            // Step 1: Identify Passenger (HashMap lookup + PassengerNotFoundException)
            System.out.print("Enter Passenger ID: ");
            String passengerId = scanner.nextLine();
            Passenger passenger = system.findPassengerById(passengerId);

            System.out.println("Booking for: " + passenger.getName() + " (" + passenger.getPhoneNumber() + ")");

            // Step 2: Choose Vehicle
            System.out.println("\nSelect Vehicle Type:");
            System.out.println("1. Bike (15 BDT / KM)");
            System.out.println("2. Car  (30 BDT / KM)");
            System.out.println("3. CNG  (20 BDT / KM)");
            System.out.print("Enter vehicle option (1-3): ");
            int vehicleChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            Vehicle selectedVehicle = system.getVehicleByIndex(vehicleChoice);

            // Step 3: Pickup, Destination, Distance, Promo Code
            System.out.print("Enter Pickup Location: ");
            String pickup = scanner.nextLine();

            System.out.print("Enter Destination: ");
            String destination = scanner.nextLine();

            System.out.print("Enter Distance in KM: ");
            double distance = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            System.out.print("Enter Promo Code (RIDE10 / SAVE20 or press Enter to skip): ");
            String promoCode = scanner.nextLine();

            // Step 4: Payment Method (Payable Interface)
            System.out.println("\nSelect Payment Method:");
            System.out.println("1. Cash");
            System.out.println("2. Digital (bKash / Nagad / Card)");
            System.out.print("Enter payment option (1-2): ");
            int paymentChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            Payable paymentMethod;
            if (paymentChoice == 2) {
                System.out.print("Enter Provider (bKash / Nagad / Card): ");
                String provider = scanner.nextLine();
                System.out.print("Enter Account/Card Number: ");
                String account = scanner.nextLine();
                paymentMethod = new DigitalPayment(provider, account);
            } else {
                paymentMethod = new CashPayment();
            }

            // Step 5: Book Ride (Dependencies used internally)
            system.bookRide(passenger, selectedVehicle, pickup, destination, distance,
                    promoCode, paymentMethod, notificationService, receiptPrinter);
            System.out.println("\nRide Booked Successfully!");

        } catch (InputMismatchException e) {
            System.out.println("[Error] Invalid input! Numeric values expected.");
            scanner.nextLine(); // Clear buffer
        } catch (PassengerNotFoundException | InvalidDistanceException | InvalidRideException | PaymentFailedException e) {
            System.out.println("[Booking Error] " + e.getMessage());
        } catch (IndexOutOfBoundsException e) {
            System.out.println("[Error] " + e.getMessage());
        }
    }

    /**
     * Displays total earnings and ride count.
     */
    private static void handleViewTotalEarnings(RideSharingSystem system) {
        System.out.println("\n--- Total System Earnings ---");
        int count = system.getTotalRidesCount();
        double earnings = system.calculateTotalEarnings();
        System.out.println("Total Completed Rides : " + count);
        System.out.printf("Total Revenue Earned  : %.2f BDT%n", earnings);
    }
}

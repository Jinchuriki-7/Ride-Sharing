import java.util.*;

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

        System.out.println();
        System.out.println("\u001B[96m+============================================================+\u001B[0m");
        System.out.println("\u001B[96m|\u001B[1m\u001B[97m        RIDE-SHARING / CAB BOOKING SYSTEM (MINI UBER)       \u001B[0m\u001B[96m|\u001B[0m");
        System.out.println("\u001B[96m|\u001B[90m       Fast  |  Reliable  |  Bike  |  Car  |  CNG           \u001B[0m\u001B[96m|\u001B[0m");
        System.out.println("\u001B[96m+============================================================+\u001B[0m");

        while (running) {
            System.out.println();
            System.out.println("\u001B[36m+---------------------- MAIN MENU ---------------------------+\u001B[0m");
            System.out.println("\u001B[36m|\u001B[0m  \u001B[93m[1]\u001B[0m Register Passenger                                     \u001B[36m|\u001B[0m");
            System.out.println("\u001B[36m|\u001B[0m  \u001B[93m[2]\u001B[0m View Passenger Information                             \u001B[36m|\u001B[0m");
            System.out.println("\u001B[36m|\u001B[0m  \u001B[93m[3]\u001B[0m View Available Vehicles                                \u001B[36m|\u001B[0m");
            System.out.println("\u001B[36m|\u001B[0m  \u001B[93m[4]\u001B[0m Book a Ride                                            \u001B[36m|\u001B[0m");
            System.out.println("\u001B[36m|\u001B[0m  \u001B[93m[5]\u001B[0m View Ride History                                      \u001B[36m|\u001B[0m");
            System.out.println("\u001B[36m|\u001B[0m  \u001B[93m[6]\u001B[0m View Total Earnings                                    \u001B[36m|\u001B[0m");
            System.out.println("\u001B[36m|\u001B[0m  \u001B[93m[7]\u001B[0m View Drivers & Unique Destinations                     \u001B[36m|\u001B[0m");
            System.out.println("\u001B[36m|\u001B[0m  \u001B[91m[8]\u001B[0m Exit                                                   \u001B[36m|\u001B[0m");
            System.out.println("\u001B[36m+------------------------------------------------------------+\u001B[0m");
            System.out.print("\u001B[1m\u001B[97mEnter your choice (1-8): \u001B[0m");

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
                        System.out.println("\u001B[92m[OK] Thank you for using Ride-Sharing System. Goodbye!\u001B[0m");
                        running = false;
                        break;
                    default:
                        System.out.println("\u001B[91m[ERROR] Invalid choice! Please select an option between 1 and 8.\u001B[0m");
                }
            } catch (InputMismatchException e) {
                System.out.println("\u001B[91m[ERROR] Invalid input! Please enter a valid numeric option.\u001B[0m");
                scanner.nextLine(); // Clear invalid input from buffer
            } catch (Exception e) {
                System.out.println("\u001B[91m[ERROR] An unexpected error occurred: " + e.getMessage() + "\u001B[0m");
            }
        }

        scanner.close();
    }

    /**
     * Handles passenger registration with custom exception handling.
     */
    private static void handleRegisterPassenger(Scanner scanner, RideSharingSystem system) {
        System.out.println("\n\u001B[94m+-- \u001B[1m\u001B[97mREGISTER PASSENGER\u001B[0m\u001B[94m -------------------------------------+\u001B[0m");
        try {
            System.out.print("  Enter Passenger ID (e.g., P01): ");
            String id = scanner.nextLine();

            System.out.print("  Enter Passenger Name        : ");
            String name = scanner.nextLine();

            System.out.print("  Enter Phone Number          : ");
            String phone = scanner.nextLine();

            system.registerPassenger(id, name, phone);
        } catch (InvalidRideException e) {
            System.out.println("\u001B[91m[ERROR] Registration Failed: " + e.getMessage() + "\u001B[0m");
        }
    }

    /**
     * Handles booking a ride with promo code, payment method, and custom exception handling.
     */
    private static void handleBookRide(Scanner scanner, RideSharingSystem system,
                                       NotificationService notificationService, ReceiptPrinter receiptPrinter) {
        System.out.println("\n\u001B[94m+-- \u001B[1m\u001B[97mBOOK A RIDE\u001B[0m\u001B[94m --------------------------------------------+\u001B[0m");

        if (!system.hasPassengers()) {
            System.out.println("\u001B[93m[NOTICE] No passengers registered yet! Please register a passenger first (Option 1).\u001B[0m");
            return;
        }

        try {
            // Step 1: Identify Passenger (HashMap lookup + PassengerNotFoundException)
            System.out.print("  Enter Passenger ID: ");
            String passengerId = scanner.nextLine();
            Passenger passenger = system.findPassengerById(passengerId);

            System.out.println("\u001B[96m[INFO] Booking for: " + passenger.getName() + " (" + passenger.getPhoneNumber() + ")\u001B[0m");

            // Step 2: Choose Vehicle
            system.viewAvailableVehicles();
            System.out.print("  Enter vehicle option (1-6): ");
            int vehicleChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            Vehicle selectedVehicle = system.getVehicleByIndex(vehicleChoice);

            // Step 3: Pickup, Destination, Distance, Promo Code
            System.out.print("  Enter Pickup Location: ");
            String pickup = scanner.nextLine();

            System.out.print("  Enter Destination    : ");
            String destination = scanner.nextLine();

            System.out.print("  Enter Distance (KM)  : ");
            double distance = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            System.out.print("  Promo Code (RIDE10 / SAVE20 or Enter to skip): ");
            String promoCode = scanner.nextLine();

            // Step 4: Payment Method (Payable Interface)
            System.out.println("\n  \u001B[36mSelect Payment Method:\u001B[0m");
            System.out.println("    \u001B[93m[1]\u001B[0m Cash");
            System.out.println("    \u001B[93m[2]\u001B[0m Digital (bKash / Nagad / Card)");
            System.out.print("  Enter payment option (1-2): ");
            int paymentChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            Payable paymentMethod;
            if (paymentChoice == 2) {
                System.out.print("  Enter Provider (bKash / Nagad / Card): ");
                String provider = scanner.nextLine();
                System.out.print("  Enter Account/Card Number          : ");
                String account = scanner.nextLine();
                paymentMethod = new DigitalPayment(provider, account);
            } else {
                paymentMethod = new CashPayment();
            }

            // Step 5: Book Ride (Dependencies used internally)
            system.bookRide(passenger, selectedVehicle, pickup, destination, distance,
                    promoCode, paymentMethod, notificationService, receiptPrinter);
            System.out.println("\u001B[92m[OK] Ride Booked Successfully!\u001B[0m");

        } catch (InputMismatchException e) {
            System.out.println("\u001B[91m[ERROR] Invalid input! Numeric values expected.\u001B[0m");
            scanner.nextLine(); // Clear buffer
        } catch (PassengerNotFoundException | InvalidDistanceException | InvalidRideException | PaymentFailedException e) {
            System.out.println("\u001B[91m[ERROR] Booking Error: " + e.getMessage() + "\u001B[0m");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("\u001B[91m[ERROR] " + e.getMessage() + "\u001B[0m");
        }
    }

    /**
     * Displays total earnings and ride count inside a framed summary box.
     */
    private static void handleViewTotalEarnings(RideSharingSystem system) {
        System.out.println("\n\u001B[94m+-- \u001B[1m\u001B[97mTOTAL SYSTEM EARNINGS\u001B[0m\u001B[94m ----------------------------------+\u001B[0m");
        int count = system.getTotalRidesCount();
        double earnings = system.calculateTotalEarnings();
        System.out.println("\u001B[92m+--------------------------------------------------+\u001B[0m");
        System.out.printf("\u001B[92m|\u001B[0m  Total Completed Rides : %-24d\u001B[92m|\u001B[0m%n", count);
        System.out.printf("\u001B[92m|\u001B[0m  Total Revenue Earned  : \u001B[1m%-24s\u001B[0m\u001B[92m|\u001B[0m%n", String.format("%.2f BDT", earnings));
        System.out.println("\u001B[92m+--------------------------------------------------+\u001B[0m");
    }
}

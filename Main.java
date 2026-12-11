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
        DistanceCalculator distanceCalculator = new DistanceCalculator();

        boolean running = true;

        ConsoleUI.printAppBanner();

        while (running) {
            ConsoleUI.printMainMenu();
            ConsoleUI.printPrompt("Enter your choice (1-8): ");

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
                        handleBookRide(scanner, system, notificationService, receiptPrinter, distanceCalculator);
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
                        ConsoleUI.printSuccess("Thank you for using Ride-Sharing System. Goodbye!");
                        running = false;
                        break;
                    default:
                        ConsoleUI.printError("Invalid choice! Please select an option between 1 and 8.");
                }
            } catch (InputMismatchException e) {
                ConsoleUI.printError("Invalid input! Please enter a valid numeric option.");
                scanner.nextLine(); // Clear invalid input from buffer
            } catch (Exception e) {
                ConsoleUI.printError("An unexpected error occurred: " + e.getMessage());
            }
        }

        scanner.close();
    }

    /**
     * Handles passenger registration with custom exception handling.
     */
    private static void handleRegisterPassenger(Scanner scanner, RideSharingSystem system) {
        ConsoleUI.printSectionHeader("REGISTER PASSENGER");
        try {
            ConsoleUI.printPrompt("  Enter Passenger ID (e.g., P01): ");
            String id = scanner.nextLine();

            ConsoleUI.printPrompt("  Enter Passenger Name        : ");
            String name = scanner.nextLine();

            ConsoleUI.printPrompt("  Enter Phone Number          : ");
            String phone = scanner.nextLine();

            system.registerPassenger(id, name, phone);
        } catch (InvalidRideException e) {
            ConsoleUI.printError("Registration Failed: " + e.getMessage());
        }
    }

    /**
     * Handles booking a ride with promo code, payment method, and custom exception handling.
     */
    private static void handleBookRide(Scanner scanner, RideSharingSystem system,
                                       NotificationService notificationService, ReceiptPrinter receiptPrinter,
                                       DistanceCalculator distanceCalculator) {
        ConsoleUI.printSectionHeader("BOOK A RIDE");

        if (!system.hasPassengers()) {
            ConsoleUI.printWarning("No passengers registered yet! Please register a passenger first (Option 1).");
            return;
        }

        try {
            // Step 1: Identify Passenger (HashMap lookup + PassengerNotFoundException)
            ConsoleUI.printPrompt("  Enter Passenger ID: ");
            String passengerId = scanner.nextLine();
            Passenger passenger = system.findPassengerById(passengerId);

            ConsoleUI.printInfo("Booking for: " + passenger.getName() + " (" + passenger.getPhoneNumber() + ")");

            // Step 2: Choose Vehicle
            System.out.println("\n  " + ConsoleUI.CYAN + "Select Vehicle Type:" + ConsoleUI.RESET);
            System.out.println("    " + ConsoleUI.YELLOW + "[1]" + ConsoleUI.RESET + " Bike  (15 BDT / KM)");
            System.out.println("    " + ConsoleUI.YELLOW + "[2]" + ConsoleUI.RESET + " Car   (30 BDT / KM)");
            System.out.println("    " + ConsoleUI.YELLOW + "[3]" + ConsoleUI.RESET + " CNG   (20 BDT / KM)");
            ConsoleUI.printPrompt("  Enter vehicle option (1-3): ");
            int vehicleChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            Vehicle selectedVehicle = system.getVehicleByIndex(vehicleChoice);

            // Step 3: Pickup, Destination, Auto-Calculated Distance, Promo Code
            ConsoleUI.printPrompt("  Enter Pickup Location: ");
            String pickup = scanner.nextLine();

            ConsoleUI.printPrompt("  Enter Destination    : ");
            String destination = scanner.nextLine();

            double distance = distanceCalculator.calculateDistance(pickup, destination);
            ConsoleUI.printInfo(String.format("Calculated Route Distance: %.2f KM", distance));

            ConsoleUI.printPrompt("  Promo Code (RIDE10 / SAVE20 or Enter to skip): ");
            String promoCode = scanner.nextLine();

            // Step 4: Payment Method (Payable Interface)
            System.out.println("\n  " + ConsoleUI.CYAN + "Select Payment Method:" + ConsoleUI.RESET);
            System.out.println("    " + ConsoleUI.YELLOW + "[1]" + ConsoleUI.RESET + " Cash");
            System.out.println("    " + ConsoleUI.YELLOW + "[2]" + ConsoleUI.RESET + " Digital (bKash / Nagad / Card)");
            ConsoleUI.printPrompt("  Enter payment option (1-2): ");
            int paymentChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            Payable paymentMethod;
            if (paymentChoice == 2) {
                ConsoleUI.printPrompt("  Enter Provider (bKash / Nagad / Card): ");
                String provider = scanner.nextLine();
                ConsoleUI.printPrompt("  Enter Account/Card Number          : ");
                String account = scanner.nextLine();
                paymentMethod = new DigitalPayment(provider, account);
            } else {
                paymentMethod = new CashPayment();
            }

            // Step 5: Book Ride (Dependencies used internally)
            system.bookRide(passenger, selectedVehicle, pickup, destination, distance,
                    promoCode, paymentMethod, notificationService, receiptPrinter);
            ConsoleUI.printSuccess("Ride Booked Successfully!");

        } catch (InputMismatchException e) {
            ConsoleUI.printError("Invalid input! Numeric values expected.");
            scanner.nextLine(); // Clear buffer
        } catch (PassengerNotFoundException | InvalidDistanceException | InvalidRideException | PaymentFailedException e) {
            ConsoleUI.printError("Booking Error: " + e.getMessage());
        } catch (IndexOutOfBoundsException e) {
            ConsoleUI.printError(e.getMessage());
        }
    }

    /**
     * Displays total earnings and ride count inside a framed summary box.
     */
    private static void handleViewTotalEarnings(RideSharingSystem system) {
        ConsoleUI.printSectionHeader("TOTAL SYSTEM EARNINGS");
        int count = system.getTotalRidesCount();
        double earnings = system.calculateTotalEarnings();
        System.out.println(ConsoleUI.GREEN + "+--------------------------------------------------+" + ConsoleUI.RESET);
        System.out.printf(ConsoleUI.GREEN + "|" + ConsoleUI.RESET + "  Total Completed Rides : %-24d" + ConsoleUI.GREEN + "|" + ConsoleUI.RESET + "%n", count);
        System.out.printf(ConsoleUI.GREEN + "|" + ConsoleUI.RESET + "  Total Revenue Earned  : " + ConsoleUI.BOLD + "%-24s" + ConsoleUI.RESET + ConsoleUI.GREEN + "|" + ConsoleUI.RESET + "%n", String.format("%.2f BDT", earnings));
        System.out.println(ConsoleUI.GREEN + "+--------------------------------------------------+" + ConsoleUI.RESET);
    }
}

import java.util.*;

/**
 * Main class provides the console menu with separate User and Admin sections.
 * Demonstrates Class & Object (Concept 1), Dependency (Concept 11),
 * and Exception Handling (Concept 12).
 */
public class Main {
    private static final String ADMIN_PASSWORD = "1234";

    // Simple terminal color constants
    public static final String RESET  = "\u001B[0m";
    public static final String CYAN   = "\u001B[36m";
    public static final String GREEN  = "\u001B[92m";
    public static final String YELLOW = "\u001B[93m";
    public static final String RED    = "\u001B[91m";
    public static final String BLUE   = "\u001B[94m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RideSharingSystem system = new RideSharingSystem();
        // Dependency objects passed into system methods when needed
        NotificationService notificationService = new NotificationService();
        ReceiptPrinter receiptPrinter = new ReceiptPrinter();

        boolean running = true;

        System.out.println();
        System.out.println(CYAN + "+============================================================+" + RESET);
        System.out.println(CYAN + "|" + YELLOW + "        RIDE-SHARING / CAB BOOKING SYSTEM (MINI UBER)       " + CYAN + "|" + RESET);
        System.out.println(CYAN + "|" + GREEN  + "       Fast  |  Reliable  |  Bike  |  Car  |  CNG           " + CYAN + "|" + RESET);
        System.out.println(CYAN + "+============================================================+" + RESET);

        while (running) {
            System.out.println();
            System.out.println(CYAN + "+-------------------- SELECT PORTAL -------------------------+" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[1]" + RESET + " User / Passenger Section                              " + CYAN + "|" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[2]" + RESET + " Admin Section                                         " + CYAN + "|" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + RED    + "[3]" + RESET + " Exit                                                  " + CYAN + "|" + RESET);
            System.out.println(CYAN + "+------------------------------------------------------------+" + RESET);
            System.out.print("Enter your choice (1-3): ");

            try {
                int portalChoice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (portalChoice) {
                    case 1:
                        runUserSection(scanner, system, notificationService, receiptPrinter);
                        break;
                    case 2:
                        runAdminSection(scanner, system);
                        break;
                    case 3:
                        System.out.println(GREEN + "[OK] Thank you for using Ride-Sharing System. Goodbye!" + RESET);
                        running = false;
                        break;
                    default:
                        System.out.println(RED + "[ERROR] Invalid choice! Please select 1, 2, or 3." + RESET);
                }
            } catch (InputMismatchException e) {
                System.out.println(RED + "[ERROR] Invalid input! Please enter a valid numeric option." + RESET);
                scanner.nextLine(); // Clear invalid input from buffer
            } catch (Exception e) {
                System.out.println(RED + "[ERROR] An unexpected error occurred: " + e.getMessage() + RESET);
            }
        }

        scanner.close();
    }

    /**
     * User / Passenger Section menu and actions.
     */
    private static void runUserSection(Scanner scanner, RideSharingSystem system,
            NotificationService notificationService, ReceiptPrinter receiptPrinter) {
        boolean inUserMenu = true;

        while (inUserMenu) {
            System.out.println();
            System.out.println(CYAN + "+------------------- USER / PASSENGER SECTION ---------------+" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[1]" + RESET + " Register as New Passenger                             " + CYAN + "|" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[2]" + RESET + " View Available Vehicles                               " + CYAN + "|" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[3]" + RESET + " Book a Ride                                           " + CYAN + "|" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[4]" + RESET + " View My Ride History                                  " + CYAN + "|" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + RED    + "[5]" + RESET + " Back to Main Portal                                   " + CYAN + "|" + RESET);
            System.out.println(CYAN + "+------------------------------------------------------------+" + RESET);
            System.out.print("Enter your choice (1-5): ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        handleRegisterPassenger(scanner, system);
                        break;
                    case 2:
                        system.viewAvailableVehicles();
                        break;
                    case 3:
                        handleBookRide(scanner, system, notificationService, receiptPrinter);
                        break;
                    case 4:
                        handleViewMyRideHistory(scanner, system);
                        break;
                    case 5:
                        inUserMenu = false;
                        break;
                    default:
                        System.out.println(RED + "[ERROR] Invalid choice! Please select an option between 1 and 5." + RESET);
                }
            } catch (InputMismatchException e) {
                System.out.println(RED + "[ERROR] Invalid input! Please enter a valid numeric option." + RESET);
                scanner.nextLine();
            }
        }
    }

    /**
     * Admin Section login and management menu.
     */
    private static void runAdminSection(Scanner scanner, RideSharingSystem system) {
        System.out.println("\n" + BLUE + "+-- ADMIN LOGIN --------------------------------------------+" + RESET);
        System.out.print("  Enter Admin Password (Hint: 1234): ");
        String password = scanner.nextLine();

        if (!ADMIN_PASSWORD.equals(password.trim())) {
            System.out.println(RED + "[ERROR] Wrong admin password! Access denied." + RESET);
            return;
        }

        System.out.println(GREEN + "[OK] Admin login successful!" + RESET);
        boolean inAdminMenu = true;

        while (inAdminMenu) {
            System.out.println();
            System.out.println(CYAN + "+---------------------- ADMIN SECTION -----------------------+" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[1]" + RESET + " View All Registered Passengers                        " + CYAN + "|" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[2]" + RESET + " View Available Vehicles                               " + CYAN + "|" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[3]" + RESET + " View Drivers & Unique Destinations                    " + CYAN + "|" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[4]" + RESET + " View All Ride History                                 " + CYAN + "|" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[5]" + RESET + " View Total System Earnings                            " + CYAN + "|" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[6]" + RESET + " Add New Driver / Rider & Vehicle                      " + CYAN + "|" + RESET);
            System.out.println(CYAN + "|" + RESET + "  " + RED    + "[7]" + RESET + " Back to Main Portal                                   " + CYAN + "|" + RESET);
            System.out.println(CYAN + "+------------------------------------------------------------+" + RESET);
            System.out.print("Enter your choice (1-7): ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        system.viewPassengerInformation();
                        break;
                    case 2:
                        system.viewAvailableVehicles();
                        break;
                    case 3:
                        system.viewDrivers();
                        system.viewSystemAnalytics();
                        break;
                    case 4:
                        handleViewMyRideHistory(scanner, system);
                        break;
                    case 5:
                        handleViewTotalEarnings(system);
                        break;
                    case 6:
                        handleRegisterDriver(scanner, system);
                        break;
                    case 7:
                        inAdminMenu = false;
                        break;
                    default:
                        System.out.println(RED + "[ERROR] Invalid choice! Please select an option between 1 and 7." + RESET);
                }
            } catch (InputMismatchException e) {
                System.out.println(RED + "[ERROR] Invalid input! Please enter a valid numeric option." + RESET);
                scanner.nextLine();
            }
        }
    }

    /**
     * Handles passenger registration with custom exception handling.
     */
    private static void handleRegisterPassenger(Scanner scanner, RideSharingSystem system) {
        System.out.println("\n" + BLUE + "+-- REGISTER PASSENGER -------------------------------------+" + RESET);
        try {
            System.out.print("  Enter Passenger ID (e.g., P01): ");
            String id = scanner.nextLine();

            System.out.print("  Enter Passenger Name        : ");
            String name = scanner.nextLine();

            System.out.print("  Enter Phone Number          : ");
            String phone = scanner.nextLine();

            system.registerPassenger(id, name, phone);
        } catch (InvalidRideException e) {
            System.out.println(RED + "[ERROR] Registration Failed: " + e.getMessage() + RESET);
        }
    }

    /**
     * Handles adding a new driver (rider) and their vehicle.
     */
    private static void handleRegisterDriver(Scanner scanner, RideSharingSystem system) {
        System.out.println("\n" + BLUE + "+-- ADD NEW DRIVER / RIDER ---------------------------------+" + RESET);
        try {
            System.out.print("  Enter Driver ID (e.g., D-107): ");
            String id = scanner.nextLine();

            System.out.print("  Enter Driver Name            : ");
            String name = scanner.nextLine();

            System.out.print("  Enter Phone Number           : ");
            String phone = scanner.nextLine();

            System.out.print("  Enter License Number         : ");
            String license = scanner.nextLine();

            System.out.println("\n  " + CYAN + "Select Vehicle Type:" + RESET);
            System.out.println("    " + YELLOW + "[1]" + RESET + " Bike  (15 BDT / KM)");
            System.out.println("    " + YELLOW + "[2]" + RESET + " Car   (30 BDT / KM)");
            System.out.println("    " + YELLOW + "[3]" + RESET + " CNG   (20 BDT / KM)");
            System.out.print("  Enter vehicle type (1-3): ");
            int typeChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            System.out.print("  Enter Vehicle Reg No (e.g., DHK-METRO-HA-9999): ");
            String regNo = scanner.nextLine();

            system.registerDriverAndVehicle(id, name, phone, license, typeChoice, regNo);
        } catch (InputMismatchException e) {
            System.out.println(RED + "[ERROR] Invalid input! Vehicle type must be 1, 2, or 3." + RESET);
            scanner.nextLine();
        } catch (InvalidRideException e) {
            System.out.println(RED + "[ERROR] Driver Registration Failed: " + e.getMessage() + RESET);
        }
    }

    /**
     * Displays ride history filtered by a specific Passenger ID.
     */
    private static void handleViewMyRideHistory(Scanner scanner, RideSharingSystem system) {
        System.out.println("\n" + BLUE + "+-- VIEW MY RIDE HISTORY -----------------------------------+" + RESET);
        try {
            System.out.print("  Enter Your Passenger ID: ");
            String passengerId = scanner.nextLine();
            system.viewPassengerRideHistory(passengerId);
        } catch (PassengerNotFoundException e) {
            System.out.println(RED + "[ERROR] " + e.getMessage() + RESET);
        }
    }

    /**
     * Handles booking a ride with promo code, payment method, and custom exception
     * handling.
     */
    private static void handleBookRide(Scanner scanner, RideSharingSystem system,
            NotificationService notificationService, ReceiptPrinter receiptPrinter) {
        System.out.println("\n" + BLUE + "+-- BOOK A RIDE --------------------------------------------+" + RESET);

        if (!system.hasPassengers()) {
            System.out.println(YELLOW + "[NOTICE] No passengers registered yet! Please register a passenger first." + RESET);
            return;
        }

        try {
            // Step 1: Identify Passenger (HashMap lookup + PassengerNotFoundException)
            System.out.print("  Enter Passenger ID: ");
            String passengerId = scanner.nextLine();
            Passenger passenger = system.findPassengerById(passengerId);

            System.out.println(CYAN + "[INFO] Booking for: " + passenger.getName() + " (" + passenger.getPhoneNumber() + ")" + RESET);

            // Step 2: Choose Vehicle
            system.viewAvailableVehicles();
            System.out.print("  Enter vehicle option (1-" + system.getVehicleCount() + "): ");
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

            System.out.print("  Is it Peak Hour (1.5x fare)? (y/n): ");
            String peakInput = scanner.nextLine().trim();
            boolean isPeakHour = peakInput.equalsIgnoreCase("y") || peakInput.equalsIgnoreCase("yes");

            System.out.print("  Promo Code (RIDE10 / SAVE20 or Enter to skip): ");
            String promoCode = scanner.nextLine();

            // Step 4: Payment Method (Payable Interface)
            System.out.println("\n  " + CYAN + "Select Payment Method:" + RESET);
            System.out.println("    " + YELLOW + "[1]" + RESET + " Cash");
            System.out.println("    " + YELLOW + "[2]" + RESET + " Digital (bKash / Nagad / Card)");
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
            system.bookRide(passenger, selectedVehicle, pickup, destination, distance, isPeakHour,
                    promoCode, paymentMethod, notificationService, receiptPrinter);
            System.out.println(GREEN + "[OK] Ride Booked Successfully!" + RESET);

        } catch (InputMismatchException e) {
            System.out.println(RED + "[ERROR] Invalid input! Numeric values expected." + RESET);
            scanner.nextLine(); // Clear buffer
        } catch (PassengerNotFoundException | InvalidDistanceException | InvalidRideException
                | PaymentFailedException e) {
            System.out.println(RED + "[ERROR] Booking Error: " + e.getMessage() + RESET);
        } catch (IndexOutOfBoundsException e) {
            System.out.println(RED + "[ERROR] " + e.getMessage() + RESET);
        }
    }

    /**
     * Displays total earnings and ride count inside a framed summary box.
     */
    private static void handleViewTotalEarnings(RideSharingSystem system) {
        System.out.println("\n" + BLUE + "+-- TOTAL SYSTEM EARNINGS ----------------------------------+" + RESET);
        int count = system.getTotalRidesCount();
        double earnings = system.calculateTotalEarnings();
        System.out.println(GREEN + "+--------------------------------------------------+" + RESET);
        System.out.printf(GREEN + "|" + RESET + "  Total Completed Rides : %-24d" + GREEN + "|" + RESET + "%n", count);
        System.out.printf(GREEN + "|" + RESET + "  Total Revenue Earned  : %-24s" + GREEN + "|" + RESET + "%n", String.format("%.2f BDT", earnings));
        System.out.println(GREEN + "+--------------------------------------------------+" + RESET);
    }
}

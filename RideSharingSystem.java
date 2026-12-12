import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/**
 * RideSharingSystem coordinates all operations:
 * - Collection Framework (Concept 13): ArrayList, HashMap, HashSet
 * - Aggregation (Concept 9): Uses Fleet
 * - Dependency (Concept 11): Uses NotificationService & ReceiptPrinter via method parameters
 * - Exception Handling (Concept 12): Throws custom checked exceptions
 */
public class RideSharingSystem {
    // Collection Framework (Concept 13)
    private ArrayList<Ride> rideHistory;              // ArrayList for ordered ride history
    private HashMap<String, Passenger> passengerMap;  // HashMap for fast O(1) passenger lookup by ID
    private HashSet<String> visitedDestinations;      // HashSet for unique destinations
    private HashSet<String> validPromoCodes;          // HashSet for unique active promo codes

    private Fleet fleet;                              // Aggregation
    private int nextRideNumber = 1001;

    // Constructor initializes collections and Fleet
    public RideSharingSystem() {
        rideHistory = new ArrayList<>();
        passengerMap = new HashMap<>();
        visitedDestinations = new HashSet<>();
        validPromoCodes = new HashSet<>();
        fleet = new Fleet("Mini Uber / Pathao Fleet");

        initializeDefaultData();
    }

    // Set up default drivers, vehicles, and promo codes
    private void initializeDefaultData() {
        // Drivers created independently (Aggregation)
        Driver driver1 = new Driver("D-101", "Rahim Uddin", "01711000001", "DL-88101", 4.9);
        Driver driver2 = new Driver("D-102", "Karim Hossain", "01812000002", "DL-88102", 4.7);
        Driver driver3 = new Driver("D-103", "Salam Mia", "01913000003", "DL-88103", 4.8);

        fleet.addDriver(driver1);
        fleet.addDriver(driver2);
        fleet.addDriver(driver3);

        fleet.addVehicle(new Bike("DHK-METRO-HA-1234", driver1));
        fleet.addVehicle(new Car("DHK-METRO-GA-5678", driver2));
        fleet.addVehicle(new CNG("DHK-METRO-THA-9012", driver3));

        // Active promo codes stored in HashSet
        validPromoCodes.add("RIDE10");
        validPromoCodes.add("SAVE20");

        // Pre-registered default passengers (Team Members)
        passengerMap.put("252-15-001", new Passenger("252-15-001", "Abdullah Bin Amir", "01700000001"));
        passengerMap.put("252-15-184", new Passenger("252-15-184", "Farhanul Haque", "01700000002"));
        passengerMap.put("252-15-355", new Passenger("252-15-355", "Moushiku Rahman", "01700000003"));
        passengerMap.put("252-15-747", new Passenger("252-15-747", "Khandhakar Asif Mahabub", "01700000004"));
        passengerMap.put("252-15-760", new Passenger("252-15-760", "Md. Atikur Rahman", "01700000005"));
    }

    /**
     * Registers a new passenger in the HashMap.
     * Throws InvalidRideException if ID already exists or fields are empty.
     */
    public void registerPassenger(String passengerId, String name, String phoneNumber) throws InvalidRideException {
        if (passengerId == null || passengerId.trim().isEmpty()) {
            throw new InvalidRideException("Passenger ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidRideException("Passenger name cannot be empty.");
        }
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new InvalidRideException("Phone number cannot be empty.");
        }

        String normalizedId = passengerId.trim().toUpperCase();
        if (passengerMap.containsKey(normalizedId)) {
            throw new InvalidRideException("Passenger ID '" + passengerId.trim() + "' already exists!");
        }

        Passenger passenger = new Passenger(passengerId.trim(), name.trim(), phoneNumber.trim());
        passengerMap.put(normalizedId, passenger);
        ConsoleUI.printSuccess("Passenger registered successfully: " + name.trim() + " (ID: " + passengerId.trim() + ")");
    }

    /**
     * Finds a passenger by ID using HashMap.
     * Throws PassengerNotFoundException if not found.
     */
    public Passenger findPassengerById(String passengerId) throws PassengerNotFoundException {
        if (passengerId == null || passengerId.trim().isEmpty()) {
            throw new PassengerNotFoundException("Passenger ID cannot be empty.");
        }
        Passenger p = passengerMap.get(passengerId.trim().toUpperCase());
        if (p == null) {
            throw new PassengerNotFoundException("Passenger with ID '" + passengerId + "' not found. Please register first.");
        }
        return p;
    }

    /**
     * Displays all registered passengers from HashMap.
     */
    public void viewPassengerInformation() {
        ConsoleUI.printSectionHeader("REGISTERED PASSENGERS (Total: " + passengerMap.size() + ")");
        if (passengerMap.isEmpty()) {
            ConsoleUI.printWarning("No passengers registered yet.");
            return;
        }
        System.out.println(ConsoleUI.GRAY + "  #  | ID          | Name                      | Phone         | Promos" + ConsoleUI.RESET);
        System.out.println(ConsoleUI.GRAY + "  ---+-------------+---------------------------+---------------+-------------" + ConsoleUI.RESET);
        int count = 1;
        for (Passenger p : passengerMap.values()) {
            System.out.printf("  %-2d | ", count++);
            p.displayPassengerInfo();
        }
    }

    /**
     * Displays all available vehicles from Fleet.
     */
    public void viewAvailableVehicles() {
        fleet.displayAllVehicles();
    }

    /**
     * Displays all registered drivers from Fleet.
     */
    public void viewDrivers() {
        fleet.displayAllDrivers();
    }

    /**
     * Returns vehicle by 1-based index.
     */
    public Vehicle getVehicleByIndex(int index) throws IndexOutOfBoundsException {
        return fleet.getVehicleByIndex(index);
    }

    /**
     * Books a ride, processes payment, sends notifications (Dependency), and prints receipt (Dependency).
     */
    public Ride bookRide(Passenger passenger, Vehicle vehicle, String pickup, String destination,
                         double distance, String promoCode, Payable paymentMethod,
                         NotificationService notificationService, ReceiptPrinter receiptPrinter)
            throws InvalidRideException, InvalidDistanceException, PaymentFailedException {

        if (passenger == null) {
            throw new InvalidRideException("Passenger cannot be null for booking.");
        }
        if (vehicle == null) {
            throw new InvalidRideException("Vehicle must be selected for booking.");
        }
        if (pickup == null || pickup.trim().isEmpty()) {
            throw new InvalidRideException("Pickup location cannot be empty.");
        }
        if (destination == null || destination.trim().isEmpty()) {
            throw new InvalidRideException("Destination cannot be empty.");
        }
        if (distance <= 0) {
            throw new InvalidDistanceException("Distance must be greater than 0 KM.");
        }

        // Start vehicle engine (Composition: Vehicle -> Engine)
        vehicle.getEngine().start();
        vehicle.updateLocation(pickup.trim());

        // Polymorphic fare calculation
        double fare = vehicle.calculateFare(distance);

        // Apply discount if promo code is valid and not yet used by this passenger
        if (promoCode != null && !promoCode.trim().isEmpty()) {
            String code = promoCode.trim().toUpperCase();
            if (validPromoCodes.contains(code) && !passenger.hasUsedPromo(code)) {
                fare = vehicle.applyDiscount(fare, code);
                passenger.markPromoUsed(code);
                ConsoleUI.printSuccess("Promo code '" + code + "' applied successfully!");
            } else {
                ConsoleUI.printWarning("Invalid or already used promo code. Regular fare applied.");
            }
        }

        // Process payment via Payable interface
        paymentMethod.processPayment(fare);

        String rideId = "RIDE-" + (nextRideNumber++);
        Ride ride = new Ride(
                rideId,
                passenger,
                vehicle.getDriver(),
                vehicle.getVehicleType(),
                vehicle.getVehicleNumber(),
                pickup.trim(),
                destination.trim(),
                distance,
                fare,
                paymentMethod.getPaymentMethod()
        );

        // Update collections
        rideHistory.add(ride);
        visitedDestinations.add(destination.trim());
        vehicle.updateLocation(destination.trim());
        vehicle.getEngine().stop();

        // Dependency usage: NotificationService & ReceiptPrinter
        if (notificationService != null) {
            notificationService.sendBookingConfirmation(passenger, ride);
            notificationService.sendDriverAlert(vehicle.getDriver(), ride);
        }
        if (receiptPrinter != null) {
            receiptPrinter.printReceipt(ride);
        }

        return ride;
    }

    /**
     * Displays the complete history of booked rides from ArrayList.
     */
    public void viewRideHistory() {
        ConsoleUI.printSectionHeader("RIDE HISTORY (Total: " + rideHistory.size() + ")");
        if (rideHistory.isEmpty()) {
            ConsoleUI.printWarning("No rides booked yet.");
            return;
        }
        for (Ride ride : rideHistory) {
            ride.displayRideDetails();
        }
    }

    /**
     * Displays unique visited destinations and active promo codes (HashSet).
     */
    public void viewSystemAnalytics() {
        ConsoleUI.printSectionHeader("SYSTEM ANALYTICS (HashSet)");
        System.out.println("  Active Promo Codes  : " + ConsoleUI.YELLOW + validPromoCodes + ConsoleUI.RESET);
        System.out.println("  Unique Destinations : " + ConsoleUI.BRIGHT_CYAN + (visitedDestinations.isEmpty() ? "None yet" : visitedDestinations) + ConsoleUI.RESET);
    }

    /**
     * Calculates total earnings from all completed rides.
     */
    public double calculateTotalEarnings() {
        double total = 0.0;
        for (Ride ride : rideHistory) {
            total += ride.getFare();
        }
        return total;
    }

    public int getTotalRidesCount() {
        return rideHistory.size();
    }

    public boolean hasPassengers() {
        return !passengerMap.isEmpty();
    }
}

import java.util.*;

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

    // Set up default drivers, vehicles, promo codes, passengers, and demo rides
    private void initializeDefaultData() {
        // 1. Pre-loaded Drivers (Aggregation)
        Driver driver1 = new Driver("D-101", "Rahim Uddin", "01711000001", "DL-88101", 4.9);
        driver1.updateLocation("Dhanmondi 27");
        Driver driver2 = new Driver("D-102", "Karim Hossain", "01812000002", "DL-88102", 4.7);
        driver2.updateLocation("Gulshan 2");
        Driver driver3 = new Driver("D-103", "Salam Mia", "01913000003", "DL-88103", 4.8);
        driver3.updateLocation("Mirpur 10");
        Driver driver4 = new Driver("D-104", "Jamal Uddin", "01614000004", "DL-88104", 4.6);
        driver4.updateLocation("Uttara Sector 7");
        Driver driver5 = new Driver("D-105", "Rafiqul Islam", "01515000005", "DL-88105", 5.0);
        driver5.updateLocation("Banani");
        Driver driver6 = new Driver("D-106", "Habibullah Khan", "01316000006", "DL-88106", 4.5);
        driver6.updateLocation("Motijheel");

        fleet.addDriver(driver1);
        fleet.addDriver(driver2);
        fleet.addDriver(driver3);
        fleet.addDriver(driver4);
        fleet.addDriver(driver5);
        fleet.addDriver(driver6);

        // 2. Pre-loaded Vehicles (Bikes, Cars, CNGs)
        Vehicle bike1 = new Bike("DHK-METRO-HA-1234", driver1);
        Vehicle car1 = new Car("DHK-METRO-GA-5678", driver2);
        Vehicle cng1 = new CNG("DHK-METRO-THA-9012", driver3);
        Vehicle bike2 = new Bike("DHK-METRO-HA-4321", driver4);
        Vehicle car2 = new Car("DHK-METRO-GA-8765", driver5);
        Vehicle cng2 = new CNG("DHK-METRO-THA-2109", driver6);

        fleet.addVehicle(bike1);
        fleet.addVehicle(car1);
        fleet.addVehicle(cng1);
        fleet.addVehicle(bike2);
        fleet.addVehicle(car2);
        fleet.addVehicle(cng2);

        // 3. Active promo codes stored in HashSet
        validPromoCodes.add("RIDE10");
        validPromoCodes.add("SAVE20");

        // 4. Pre-registered default passengers (5 Team Members + 3 Extra Demo Passengers)
        Passenger p1 = new Passenger("252-15-001", "Abdullah Bin Amir", "01700000001");
        Passenger p2 = new Passenger("252-15-184", "Farhanul Haque", "01700000002");
        Passenger p3 = new Passenger("252-15-355", "Moushiku Rahman", "01700000003");
        Passenger p4 = new Passenger("252-15-747", "Khandhakar Asif Mahabub", "01700000004");
        Passenger p5 = new Passenger("252-15-760", "Md. Atikur Rahman", "01700000005");
        Passenger p6 = new Passenger("P-101", "Tanvir Ahmed", "01711223344");
        Passenger p7 = new Passenger("P-102", "Nusrat Jahan", "01822334455");
        Passenger p8 = new Passenger("P-103", "Sajib Chowdhury", "01933445566");

        passengerMap.put("252-15-001", p1);
        passengerMap.put("252-15-184", p2);
        passengerMap.put("252-15-355", p3);
        passengerMap.put("252-15-747", p4);
        passengerMap.put("252-15-760", p5);
        passengerMap.put("P-101", p6);
        passengerMap.put("P-102", p7);
        passengerMap.put("P-103", p8);

        // 5. Pre-loaded Demo Ride History, Earnings & Unique Destinations
        addDemoRide(p1, bike1, "Dhanmondi 27", "Gulshan 2", 10.0, "Cash");
        addDemoRide(p2, car1, "Banani", "Uttara Sector 7", 12.5, "bKash (01700000002)");
        addDemoRide(p3, cng1, "Mirpur 10", "Motijheel", 14.0, "Nagad (01700000003)");
        addDemoRide(p4, car2, "Farmgate", "Bashundhara R/A", 11.0, "Card (4532****1122)");
        addDemoRide(p5, bike2, "Uttara Sector 3", "Banani", 9.0, "Cash");
        addDemoRide(p6, cng2, "Mohakhali", "Gulshan 2", 4.5, "Cash");
    }

    // Helper method to populate initial demo rides cleanly
    private void addDemoRide(Passenger passenger, Vehicle vehicle, String pickup, String destination,
                             double distance, String paymentMethod) {
        double fare = vehicle.calculateFare(distance);
        String rideId = "RIDE-" + (nextRideNumber++);
        Ride ride = new Ride(
                rideId,
                passenger,
                vehicle.getDriver(),
                vehicle.getVehicleType(),
                vehicle.getVehicleNumber(),
                pickup,
                destination,
                distance,
                fare,
                paymentMethod
        );
        rideHistory.add(ride);
        visitedDestinations.add(destination);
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
        System.out.println(Main.GREEN + "[OK] Passenger registered successfully: " + name.trim() + " (ID: " + passengerId.trim() + ")" + Main.RESET);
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
     * Registers a new driver (rider) along with their vehicle in the Fleet.
     */
    public void registerDriverAndVehicle(String driverId, String name, String phoneNumber,
                                         String licenseNumber, int vehicleTypeChoice, String vehicleNumber)
            throws InvalidRideException {
        if (driverId == null || driverId.trim().isEmpty()) {
            throw new InvalidRideException("Driver ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidRideException("Driver name cannot be empty.");
        }
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new InvalidRideException("Phone number cannot be empty.");
        }
        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            throw new InvalidRideException("Vehicle registration number cannot be empty.");
        }

        for (Driver d : fleet.getDrivers()) {
            if (d.getId().equalsIgnoreCase(driverId.trim())) {
                throw new InvalidRideException("Driver ID '" + driverId.trim() + "' already exists!");
            }
        }

        String license = (licenseNumber == null || licenseNumber.trim().isEmpty())
                ? "DL-" + driverId.trim()
                : licenseNumber.trim();

        Driver newDriver = new Driver(driverId.trim(), name.trim(), phoneNumber.trim(), license, 5.0);
        Vehicle newVehicle;
        switch (vehicleTypeChoice) {
            case 1:
                newVehicle = new Bike(vehicleNumber.trim(), newDriver);
                break;
            case 2:
                newVehicle = new Car(vehicleNumber.trim(), newDriver);
                break;
            case 3:
                newVehicle = new CNG(vehicleNumber.trim(), newDriver);
                break;
            default:
                throw new InvalidRideException("Invalid vehicle type! Choose 1 (Bike), 2 (Car), or 3 (CNG).");
        }

        fleet.addDriver(newDriver);
        fleet.addVehicle(newVehicle);
        System.out.println(Main.GREEN + "[OK] Driver & " + newVehicle.getVehicleType()
                + " registered successfully: " + name.trim() + " (ID: " + driverId.trim() + ")" + Main.RESET);
    }

    public int getVehicleCount() {
        return fleet.getVehicles().size();
    }

    /**
     * Displays all registered passengers from HashMap.
     */
    public void viewPassengerInformation() {
        System.out.println("\n" + Main.BLUE + "+-- REGISTERED PASSENGERS (Total: " + passengerMap.size() + ") -----------------------+" + Main.RESET);
        if (passengerMap.isEmpty()) {
            System.out.println(Main.YELLOW + "[NOTICE] No passengers registered yet." + Main.RESET);
            return;
        }
        System.out.println("  #  | ID          | Name                      | Phone         | Promos");
        System.out.println("  ---+-------------+---------------------------+---------------+-------------");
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
                         double distance, boolean isPeakHour, String promoCode, Payable paymentMethod,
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

        // Polymorphic fare calculation (Method Overriding + Method Overloading for Peak Hour)
        double fare;
        if (isPeakHour) {
            fare = vehicle.calculateFare(distance, 1.5);
            System.out.println(Main.YELLOW + "[INFO] Peak Hour surge (1.5x) applied!" + Main.RESET);
        } else {
            fare = vehicle.calculateFare(distance);
        }

        // Apply discount if promo code is valid and not yet used by this passenger
        if (promoCode != null && !promoCode.trim().isEmpty()) {
            String code = promoCode.trim().toUpperCase();
            if (validPromoCodes.contains(code) && !passenger.hasUsedPromo(code)) {
                fare = vehicle.applyDiscount(fare, code);
                passenger.markPromoUsed(code);
                System.out.println(Main.GREEN + "[OK] Promo code '" + code + "' applied successfully!" + Main.RESET);
            } else {
                System.out.println(Main.YELLOW + "[NOTICE] Invalid or already used promo code. Regular fare applied." + Main.RESET);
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
     * Displays ride history for a specific passenger ID.
     */
    public void viewPassengerRideHistory(String passengerId) throws PassengerNotFoundException {
        Passenger passenger = findPassengerById(passengerId);
        System.out.println("\n" + Main.BLUE + "+-- RIDE HISTORY FOR: " + passenger.getName() + " (" + passenger.getId() + ") --+" + Main.RESET);
        int count = 0;
        for (Ride ride : rideHistory) {
            if (ride.getPassenger() != null && ride.getPassenger().getId().equalsIgnoreCase(passenger.getId())) {
                ride.displayRideDetails();
                count++;
            }
        }
        if (count == 0) {
            System.out.println(Main.YELLOW + "[NOTICE] No rides booked by " + passenger.getName() + " yet." + Main.RESET);
        }
    }

    /**
     * Displays the complete history of booked rides from ArrayList.
     */
    public void viewRideHistory() {
        System.out.println("\n" + Main.BLUE + "+-- RIDE HISTORY (Total: " + rideHistory.size() + ") --------------------------------+" + Main.RESET);
        if (rideHistory.isEmpty()) {
            System.out.println(Main.YELLOW + "[NOTICE] No rides booked yet." + Main.RESET);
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
        System.out.println("\n" + Main.BLUE + "+-- SYSTEM ANALYTICS (HashSet) -----------------------------+" + Main.RESET);
        System.out.println("  Active Promo Codes  : " + Main.YELLOW + validPromoCodes + Main.RESET);
        System.out.println("  Unique Destinations : " + Main.CYAN + (visitedDestinations.isEmpty() ? "None yet" : visitedDestinations) + Main.RESET);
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

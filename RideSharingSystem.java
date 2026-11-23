import java.util.ArrayList;

/**
 * RideSharingSystem coordinates operations:
 * - Registering and viewing passengers
 * - Managing available vehicles and drivers
 * - Booking rides and computing fares
 * - Storing and viewing ride history
 * - Calculating total earnings
 */
public class RideSharingSystem {
    private ArrayList<Passenger> passengers;
    private ArrayList<Ride> rideHistory;
    private ArrayList<Vehicle> availableVehicles;
    private int nextRideNumber = 1001;

    // Constructor initializes lists and default available vehicles with drivers
    public RideSharingSystem() {
        passengers = new ArrayList<>();
        rideHistory = new ArrayList<>();
        availableVehicles = new ArrayList<>();

        initializeDefaultVehicles();
    }

    // Set up default vehicles with drivers for instant booking
    private void initializeDefaultVehicles() {
        Driver driver1 = new Driver("D-101", "Rahim Uddin", "01711000001");
        Driver driver2 = new Driver("D-102", "Karim Hossain", "01812000002");
        Driver driver3 = new Driver("D-103", "Salam Mia", "01913000003");

        availableVehicles.add(new Bike("DHK-METRO-HA-1234", driver1));
        availableVehicles.add(new Car("DHK-METRO-GA-5678", driver2));
        availableVehicles.add(new CNG("DHK-METRO-THA-9012", driver3));
    }

    /**
     * Registers a new passenger in the system.
     * Throws IllegalArgumentException if ID already exists or fields are empty.
     */
    public void registerPassenger(String passengerId, String name, String phoneNumber) throws IllegalArgumentException {
        if (passengerId == null || passengerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Passenger ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Passenger name cannot be empty.");
        }
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }

        // Check for duplicate ID
        for (Passenger p : passengers) {
            if (p.getPassengerId().equalsIgnoreCase(passengerId.trim())) {
                throw new IllegalArgumentException("Passenger ID already exists! Please use a unique ID.");
            }
        }

        Passenger passenger = new Passenger(passengerId.trim(), name.trim(), phoneNumber.trim());
        passengers.add(passenger);
        System.out.println(" Passenger registered successfully: " + name + " (ID: " + passengerId + ")");
    }

    /**
     * Finds a passenger by ID.
     */
    public Passenger findPassengerById(String passengerId) {
        for (Passenger p : passengers) {
            if (p.getPassengerId().equalsIgnoreCase(passengerId.trim())) {
                return p;
            }
        }
        return null;
    }

    /**
     * Displays all registered passengers.
     */
    public void viewPassengerInformation() {
        System.out.println("\n--- Registered Passengers ---");
        if (passengers.isEmpty()) {
            System.out.println("No passengers registered yet.");
            return;
        }
        for (int i = 0; i < passengers.size(); i++) {
            System.out.print((i + 1) + ". ");
            passengers.get(i).displayPassengerInfo();
        }
    }

    /**
     * Displays all available vehicle types and details.
     */
    public void viewAvailableVehicles() {
        System.out.println("\n--- Available Vehicles ---");
        for (int i = 0; i < availableVehicles.size(); i++) {
            System.out.print("[" + (i + 1) + "] ");
            availableVehicles.get(i).displayVehicleDetails();
        }
    }

    /**
     * Returns vehicle by index (1-based index).
     */
    public Vehicle getVehicleByIndex(int index) throws IndexOutOfBoundsException {
        if (index < 1 || index > availableVehicles.size()) {
            throw new IndexOutOfBoundsException("Invalid vehicle selection option.");
        }
        return availableVehicles.get(index - 1);
    }

    /**
     * Books a ride and records it in ride history.
     */
    public Ride bookRide(Passenger passenger, Vehicle vehicle, String pickup, String destination, double distance)
            throws IllegalArgumentException {
        if (passenger == null) {
            throw new IllegalArgumentException("Passenger cannot be null for booking.");
        }
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle must be selected for booking.");
        }
        if (pickup == null || pickup.trim().isEmpty()) {
            throw new IllegalArgumentException("Pickup location cannot be empty.");
        }
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination cannot be empty.");
        }
        if (distance <= 0) {
            throw new IllegalArgumentException("Distance must be greater than 0 KM.");
        }

        // Polymorphic fare calculation
        double fare = vehicle.calculateFare(distance);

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
                fare
        );

        rideHistory.add(ride);
        return ride;
    }

    /**
     * Displays the complete history of booked rides.
     */
    public void viewRideHistory() {
        System.out.println("\n--- Ride History ---");
        if (rideHistory.isEmpty()) {
            System.out.println("No rides booked yet.");
            return;
        }

        for (Ride ride : rideHistory) {
            ride.displayRideDetails();
        }
    }

    /**
     * Calculates and displays total earnings from all completed rides.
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

    public ArrayList<Passenger> getPassengers() {
        return passengers;
    }
}

/**
 * Driver class extends Person (Concept 4: Inheritance) and implements Trackable (Concept 7: Interface).
 * Demonstrates Association (Concept 8) with Vehicle, and Constructor Overloading & Copy Constructor (Concept 2).
 */
public class Driver extends Person implements Trackable {
    private String licenseNumber;
    private double rating;
    private String currentLocation;
    private Vehicle assignedVehicle; // Association: Driver is associated with a Vehicle

    // Default Constructor
    public Driver() {
        super();
        this.licenseNumber = "N/A";
        this.rating = 5.0;
        this.currentLocation = "Dhaka";
    }

    // Parameterized Constructor (3 args - keeps backward compatibility)
    public Driver(String driverId, String name, String phoneNumber) {
        super(driverId, name, phoneNumber);
        this.licenseNumber = "DL-" + driverId;
        this.rating = 4.8;
        this.currentLocation = "Dhaka Central";
    }

    // Overloaded Parameterized Constructor (5 args)
    public Driver(String driverId, String name, String phoneNumber, String licenseNumber, double rating) {
        super(driverId, name, phoneNumber);
        this.licenseNumber = licenseNumber;
        this.rating = rating;
        this.currentLocation = "Dhaka Central";
    }

    // Copy Constructor (Concept 2: Constructor)
    public Driver(Driver other) {
        super(other.getId(), other.getName(), other.getPhoneNumber());
        this.licenseNumber = other.licenseNumber;
        this.rating = other.rating;
        this.currentLocation = other.currentLocation;
        this.assignedVehicle = other.assignedVehicle;
    }

    // Backward-compatible getter/setter for driverId
    public String getDriverId() {
        return getId();
    }

    public void setDriverId(String driverId) {
        setId(driverId);
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        if (rating >= 1.0 && rating <= 5.0) {
            this.rating = rating;
        }
    }

    public Vehicle getAssignedVehicle() {
        return assignedVehicle;
    }

    public void setAssignedVehicle(Vehicle assignedVehicle) {
        this.assignedVehicle = assignedVehicle;
    }

    // Trackable Interface implementation
    @Override
    public String getCurrentLocation() {
        return currentLocation;
    }

    @Override
    public void updateLocation(String newLocation) {
        this.currentLocation = newLocation;
    }

    // Polymorphic method overriding Person.displayRole()
    @Override
    public void displayRole() {
        System.out.println("Role: Driver | License: " + licenseNumber + " | Rating: " + rating + "/5.0");
    }

    // Display driver information in aligned format
    public void displayDriverInfo() {
        System.out.printf("  " + ConsoleUI.CYAN + "%-6s" + ConsoleUI.RESET + " | %-18s | %-13s | " + ConsoleUI.YELLOW + "%.1f/5.0" + ConsoleUI.RESET + " | %s%n",
                getId(), getName(), getPhoneNumber(), rating, currentLocation);
    }
}

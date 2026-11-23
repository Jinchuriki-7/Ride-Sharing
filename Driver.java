/**
 * Driver class represents a driver in the ride-sharing system.
 * Follows encapsulation by keeping fields private with getters and setters.
 */
public class Driver {
    private String driverId;
    private String name;
    private String phoneNumber;

    // Parameterized constructor
    public Driver(String driverId, String name, String phoneNumber) {
        this.driverId = driverId;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    // Getters and Setters
    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Display driver information
    public void displayDriverInfo() {
        System.out.println("Driver ID: " + driverId + " | Name: " + name + " | Phone: " + phoneNumber);
    }
}

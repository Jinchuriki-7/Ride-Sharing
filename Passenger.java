/**
 * Passenger class represents a user/passenger in the ride-sharing system.
 * Follows encapsulation with private fields, getters, and setters.
 */
public class Passenger {
    private String passengerId;
    private String name;
    private String phoneNumber;

    // Parameterized constructor
    public Passenger(String passengerId, String name, String phoneNumber) {
        this.passengerId = passengerId;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    // Getters and Setters
    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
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

    // Display passenger information
    public void displayPassengerInfo() {
        System.out.println("Passenger ID: " + passengerId + " | Name: " + name + " | Phone: " + phoneNumber);
    }
}

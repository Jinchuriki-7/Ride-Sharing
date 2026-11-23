/**
 * Vehicle is an abstract base class demonstrating Abstraction in OOP.
 * Specific vehicle types (Bike, Car, CNG) inherit from this class.
 */
public abstract class Vehicle {
    private String vehicleType;
    private String vehicleNumber;
    private double ratePerKm;
    private Driver driver;

    // Constructor
    public Vehicle(String vehicleType, String vehicleNumber, double ratePerKm, Driver driver) {
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.ratePerKm = ratePerKm;
        this.driver = driver;
    }

    // Getters and Setters
    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    public void setRatePerKm(double ratePerKm) {
        this.ratePerKm = ratePerKm;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /**
     * Abstract method for calculating fare based on distance.
     * Demonstrates Polymorphism as each subclass implements its own calculation.
     *
     * @param distance Distance traveled in kilometers.
     * @return Total fare in BDT.
     */
    public abstract double calculateFare(double distance);

    // Display vehicle and assigned driver details
    public void displayVehicleDetails() {
        System.out.println("Type: " + vehicleType +
                " | Reg No: " + vehicleNumber +
                " | Rate: " + ratePerKm + " BDT/KM" +
                " | Driver: " + (driver != null ? driver.getName() + " (" + driver.getPhoneNumber() + ")" : "Not Assigned"));
    }
}

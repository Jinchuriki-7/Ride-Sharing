/**
 * Vehicle is an abstract base class demonstrating Abstraction (Concept 6) and Interfaces (Concept 7).
 * Demonstrates Composition (Concept 10) with Engine, Association (Concept 8) with Driver,
 * and Polymorphism (Concept 5) via method overriding and method overloading.
 */
public abstract class Vehicle implements Trackable, Discountable {
    private String vehicleType;
    private String vehicleNumber;
    private double ratePerKm;
    private Driver driver;       // Association: Vehicle is associated with a Driver
    private Engine engine;       // Composition: Vehicle strictly owns its Engine
    private String currentLocation;

    // Constructor
    public Vehicle(String vehicleType, String vehicleNumber, double ratePerKm, Driver driver, String engineType, int horsePower) {
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.ratePerKm = ratePerKm;
        this.driver = driver;
        this.engine = new Engine(engineType, horsePower); // Composition: created inside Vehicle
        this.currentLocation = "Dhaka Hub";

        if (driver != null) {
            driver.setAssignedVehicle(this); // Bidirectional Association
        }
    }

    // Getters and Setters (Encapsulation)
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

    public Engine getEngine() {
        return engine;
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

    // Discountable Interface implementation
    @Override
    public double applyDiscount(double fare, String promoCode) {
        if (promoCode != null && promoCode.equalsIgnoreCase("RIDE10")) {
            return fare * 0.90; // 10% discount
        } else if (promoCode != null && promoCode.equalsIgnoreCase("SAVE20")) {
            return Math.max(0, fare - 20.0); // 20 BDT flat discount
        }
        return fare;
    }

    /**
     * Abstract method for calculating fare based on distance (Runtime Polymorphism).
     */
    public abstract double calculateFare(double distance);

    /**
     * Overloaded method for calculating fare with surge multiplier (Compile-time Polymorphism).
     */
    public double calculateFare(double distance, double surgeMultiplier) {
        return calculateFare(distance) * surgeMultiplier;
    }

    // Display vehicle, engine, and assigned driver details
    public void displayVehicleDetails() {
        System.out.printf(ConsoleUI.YELLOW + "%-5s" + ConsoleUI.RESET + " | %-18s | " + ConsoleUI.GREEN + "%6.2f BDT/KM" + ConsoleUI.RESET + " | %-25s | %s%n",
                vehicleType,
                vehicleNumber,
                ratePerKm,
                engine.getEngineSpecs(),
                (driver != null ? driver.getName() + " (" + driver.getPhoneNumber() + ")" : "Not Assigned"));
    }
}

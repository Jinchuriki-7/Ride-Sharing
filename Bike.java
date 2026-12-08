/**
 * Bike class extends Vehicle (Concept 4: Inheritance).
 * Rate: 15 BDT per KM.
 */
public class Bike extends Vehicle {
    private static final double BIKE_RATE = 15.0;

    public Bike(String vehicleNumber, Driver driver) {
        super("Bike", vehicleNumber, BIKE_RATE, driver, "150cc Single-Cylinder", 13);
    }

    /**
     * Implements polymorphic calculateFare method (Concept 5: Polymorphism).
     * Formula: Distance * 15 BDT
     */
    @Override
    public double calculateFare(double distance) {
        return distance * BIKE_RATE;
    }
}

/**
 * Car class extends Vehicle (demonstrating Inheritance).
 * Rate: 30 BDT per KM.
 */
public class Car extends Vehicle {
    private static final double CAR_RATE = 30.0;

    public Car(String vehicleNumber, Driver driver) {
        super("Car", vehicleNumber, CAR_RATE, driver);
    }

    /**
     * Implements polymorphic calculateFare method.
     * Formula: Distance * 30 BDT
     */
    @Override
    public double calculateFare(double distance) {
        return distance * CAR_RATE;
    }
}

/**
 * Car class extends Vehicle (Concept 4: Inheritance).
 * Rate: 30 BDT per KM.
 */
public class Car extends Vehicle {
    private static final double CAR_RATE = 30.0;

    public Car(String vehicleNumber, Driver driver) {
        super("Car", vehicleNumber, CAR_RATE, driver, "1500cc Hybrid Petrol", 110);
    }

    /**
     * Implements polymorphic calculateFare method (Concept 5: Polymorphism).
     * Formula: Distance * 30 BDT
     */
    @Override
    public double calculateFare(double distance) {
        return distance * CAR_RATE;
    }
}

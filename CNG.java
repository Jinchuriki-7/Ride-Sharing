/**
 * CNG class extends Vehicle (Concept 4: Inheritance).
 * Rate: 20 BDT per KM.
 */
public class CNG extends Vehicle {
    private static final double CNG_RATE = 20.0;

    public CNG(String vehicleNumber, Driver driver) {
        super("CNG", vehicleNumber, CNG_RATE, driver, "200cc 4-Stroke Gas", 11);
    }

    /**
     * Implements polymorphic calculateFare method (Concept 5: Polymorphism).
     * Formula: Distance * 20 BDT
     */
    @Override
    public double calculateFare(double distance) {
        return distance * CNG_RATE;
    }
}

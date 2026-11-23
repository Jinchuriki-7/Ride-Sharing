/**
 * CNG class extends Vehicle (demonstrating Inheritance).
 * Rate: 20 BDT per KM.
 */
public class CNG extends Vehicle {
    private static final double CNG_RATE = 20.0;

    public CNG(String vehicleNumber, Driver driver) {
        super("CNG", vehicleNumber, CNG_RATE, driver);
    }

    /**
     * Implements polymorphic calculateFare method.
     * Formula: Distance * 20 BDT
     */
    @Override
    public double calculateFare(double distance) {
        return distance * CNG_RATE;
    }
}

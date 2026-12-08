/**
 * Ride class stores details of an individual booked ride.
 * Demonstrates Association (Concept 8) with Passenger & Driver,
 * and Composition (Concept 10) with Route.
 */
public class Ride {
    private String rideId;
    private Passenger passenger;   // Association
    private Driver driver;         // Association
    private String vehicleType;
    private String vehicleNumber;
    private Route route;           // Composition: Ride owns its Route
    private double fare;
    private String paymentMethod;

    // Constructor
    public Ride(String rideId, Passenger passenger, Driver driver, String vehicleType,
                String vehicleNumber, String pickupLocation, String destination,
                double distance, double fare, String paymentMethod) {
        this.rideId = rideId;
        this.passenger = passenger;
        this.driver = driver;
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        // Composition: Route is instantiated inside Ride
        this.route = new Route(pickupLocation, destination, distance);
        this.fare = fare;
        this.paymentMethod = paymentMethod;
    }

    // Getters and Setters
    public String getRideId() {
        return rideId;
    }

    public void setRideId(String rideId) {
        this.rideId = rideId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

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

    public Route getRoute() {
        return route;
    }

    public String getPickupLocation() {
        return route.getPickupLocation();
    }

    public String getDestination() {
        return route.getDestination();
    }

    public double getDistance() {
        return route.getDistance();
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    // Display formatted ride receipt/details
    public void displayRideDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Ride ID          : " + rideId);
        System.out.println("Passenger Name   : " + (passenger != null ? passenger.getName() : "N/A"));
        System.out.println("Passenger Phone  : " + (passenger != null ? passenger.getPhoneNumber() : "N/A"));
        System.out.println("Vehicle Type     : " + vehicleType);
        System.out.println("Vehicle Reg No   : " + vehicleNumber);
        System.out.println("Assigned Driver  : " + (driver != null ? driver.getName() : "N/A"));
        System.out.println("Driver Phone     : " + (driver != null ? driver.getPhoneNumber() : "N/A"));
        System.out.println("Pickup Location  : " + route.getPickupLocation());
        System.out.println("Destination      : " + route.getDestination());
        System.out.printf("Distance Traveled: %.2f KM%n", route.getDistance());
        System.out.printf("Total Fare       : %.2f BDT%n", fare);
        System.out.println("Payment Method   : " + paymentMethod);
        System.out.println("----------------------------------------");
    }
}

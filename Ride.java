/**
 * Ride class stores details of an individual booked ride.
 */
public class Ride {
    private String rideId;
    private Passenger passenger;
    private Driver driver;
    private String vehicleType;
    private String vehicleNumber;
    private String pickupLocation;
    private String destination;
    private double distance;
    private double fare;

    // Constructor
    public Ride(String rideId, Passenger passenger, Driver driver, String vehicleType,
                String vehicleNumber, String pickupLocation, String destination,
                double distance, double fare) {
        this.rideId = rideId;
        this.passenger = passenger;
        this.driver = driver;
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.pickupLocation = pickupLocation;
        this.destination = destination;
        this.distance = distance;
        this.fare = fare;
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

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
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
        System.out.println("Pickup Location  : " + pickupLocation);
        System.out.println("Destination      : " + destination);
        System.out.printf("Distance Traveled: %.2f KM%n", distance);
        System.out.printf("Total Fare       : %.2f BDT%n", fare);
        System.out.println("----------------------------------------");
    }
}

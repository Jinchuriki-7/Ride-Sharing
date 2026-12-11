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

    // Display formatted ride receipt/details inside a clean box
    public void displayRideDetails() {
        System.out.println(ConsoleUI.CYAN + "+----------------------------------------------------------+" + ConsoleUI.RESET);
        System.out.printf(ConsoleUI.CYAN + "|" + ConsoleUI.RESET + " Ride ID           : " + ConsoleUI.BOLD + ConsoleUI.WHITE + "%-36s" + ConsoleUI.RESET + ConsoleUI.CYAN + "|" + ConsoleUI.RESET + "%n", rideId);
        System.out.printf(ConsoleUI.CYAN + "|" + ConsoleUI.RESET + " Passenger         : %-36s" + ConsoleUI.CYAN + "|" + ConsoleUI.RESET + "%n", (passenger != null ? passenger.getName() + " (" + passenger.getPhoneNumber() + ")" : "N/A"));
        System.out.printf(ConsoleUI.CYAN + "|" + ConsoleUI.RESET + " Vehicle           : %-36s" + ConsoleUI.CYAN + "|" + ConsoleUI.RESET + "%n", vehicleType + " [" + vehicleNumber + "]");
        System.out.printf(ConsoleUI.CYAN + "|" + ConsoleUI.RESET + " Assigned Driver   : %-36s" + ConsoleUI.CYAN + "|" + ConsoleUI.RESET + "%n", (driver != null ? driver.getName() + " (" + driver.getPhoneNumber() + ")" : "N/A"));
        System.out.printf(ConsoleUI.CYAN + "|" + ConsoleUI.RESET + " Pickup Location   : %-36s" + ConsoleUI.CYAN + "|" + ConsoleUI.RESET + "%n", route.getPickupLocation());
        System.out.printf(ConsoleUI.CYAN + "|" + ConsoleUI.RESET + " Destination       : %-36s" + ConsoleUI.CYAN + "|" + ConsoleUI.RESET + "%n", route.getDestination());
        System.out.printf(ConsoleUI.CYAN + "|" + ConsoleUI.RESET + " Distance Traveled : %-36s" + ConsoleUI.CYAN + "|" + ConsoleUI.RESET + "%n", String.format("%.2f KM", route.getDistance()));
        System.out.printf(ConsoleUI.CYAN + "|" + ConsoleUI.RESET + " Total Fare        : " + ConsoleUI.GREEN + ConsoleUI.BOLD + "%-36s" + ConsoleUI.RESET + ConsoleUI.CYAN + "|" + ConsoleUI.RESET + "%n", String.format("%.2f BDT", fare));
        System.out.printf(ConsoleUI.CYAN + "|" + ConsoleUI.RESET + " Payment Method    : %-36s" + ConsoleUI.CYAN + "|" + ConsoleUI.RESET + "%n", paymentMethod);
        System.out.println(ConsoleUI.CYAN + "+----------------------------------------------------------+" + ConsoleUI.RESET);
    }
}

/**
 * Route class demonstrates Composition (Concept 10: Composition).
 * A Route object is created and owned by a Ride and cannot exist without that Ride.
 */
public class Route {
    private String pickupLocation;
    private String destination;
    private double distance;

    public Route(String pickupLocation, String destination, double distance) {
        this.pickupLocation = pickupLocation;
        this.destination = destination;
        this.distance = distance;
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

    public String getRouteSummary() {
        return pickupLocation + " -> " + destination + String.format(" (%.2f KM)", distance);
    }
}

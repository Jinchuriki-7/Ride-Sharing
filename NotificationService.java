/**
 * NotificationService demonstrates Dependency (Concept 11: Dependency).
 * RideSharingSystem depends on NotificationService via method parameters (uses-a relationship)
 * rather than holding it as a permanent field.
 */
public class NotificationService {
    public void sendBookingConfirmation(Passenger passenger, Ride ride) {
        if (passenger != null && ride != null) {
            System.out.println("\u001B[96m[SMS -> " + passenger.getPhoneNumber() + "]\u001B[0m "
                    + "Ride " + ride.getRideId() + " confirmed! Driver " + ride.getDriver().getName()
                    + " (" + ride.getVehicleType() + ") is on the way.");
        }
    }

    public void sendDriverAlert(Driver driver, Ride ride) {
        if (driver != null && ride != null) {
            System.out.println("\u001B[95m[Driver App -> " + driver.getName() + "]\u001B[0m "
                    + "New pickup at " + ride.getPickupLocation() + " for " + ride.getPassenger().getName() + ".");
        }
    }
}

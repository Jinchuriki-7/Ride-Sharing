/**
 * NotificationService demonstrates Dependency (Concept 11: Dependency).
 * RideSharingSystem depends on NotificationService via method parameters (uses-a relationship)
 * rather than holding it as a permanent field.
 */
public class NotificationService {
    public void sendBookingConfirmation(Passenger passenger, Ride ride) {
        if (passenger != null && ride != null) {
            System.out.println(ConsoleUI.BRIGHT_CYAN + "[SMS -> " + passenger.getPhoneNumber() + "] " + ConsoleUI.RESET
                    + "Ride " + ride.getRideId() + " confirmed! Driver " + ride.getDriver().getName()
                    + " (" + ride.getVehicleType() + ") is on the way.");
        }
    }

    public void sendDriverAlert(Driver driver, Ride ride) {
        if (driver != null && ride != null) {
            System.out.println(ConsoleUI.MAGENTA + "[Driver App -> " + driver.getName() + "] " + ConsoleUI.RESET
                    + "New pickup at " + ride.getPickupLocation() + " for " + ride.getPassenger().getName() + ".");
        }
    }
}

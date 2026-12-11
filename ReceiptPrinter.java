/**
 * ReceiptPrinter demonstrates Dependency (Concept 11: Dependency).
 * Depends on a Ride object passed to printReceipt(Ride ride) to format output.
 */
public class ReceiptPrinter {
    public void printReceipt(Ride ride) {
        if (ride == null) {
            System.out.println("[ReceiptPrinter] Cannot print receipt for null ride.");
            return;
        }
        System.out.println();
        System.out.println(ConsoleUI.BRIGHT_CYAN + "=================[ OFFICIAL RIDE RECEIPT ]=================" + ConsoleUI.RESET);
        ride.displayRideDetails();
        System.out.println(ConsoleUI.GRAY + "          Thank you for riding with Mini Uber!             " + ConsoleUI.RESET);
    }
}

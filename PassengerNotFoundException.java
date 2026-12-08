/**
 * Custom Checked Exception when a passenger ID is not found (Concept 12: Exception Handling).
 */
public class PassengerNotFoundException extends Exception {
    public PassengerNotFoundException(String message) {
        super(message);
    }
}

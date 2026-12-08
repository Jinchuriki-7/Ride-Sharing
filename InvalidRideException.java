/**
 * Custom Checked Exception for general ride booking errors (Concept 12: Exception Handling).
 */
public class InvalidRideException extends Exception {
    public InvalidRideException(String message) {
        super(message);
    }
}

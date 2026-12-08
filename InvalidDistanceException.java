/**
 * Custom Checked Exception for invalid ride distances (Concept 12: Exception Handling).
 */
public class InvalidDistanceException extends Exception {
    public InvalidDistanceException(String message) {
        super(message);
    }
}

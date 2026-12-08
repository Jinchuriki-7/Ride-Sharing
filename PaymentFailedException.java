/**
 * Custom Checked Exception for payment processing failures (Concept 12: Exception Handling).
 */
public class PaymentFailedException extends Exception {
    public PaymentFailedException(String message) {
        super(message);
    }
}

/**
 * Interface: Payable
 * Demonstrates Abstraction via Interface (Concept 7: Interface).
 * Implemented by CashPayment and DigitalPayment.
 */
public interface Payable {
    boolean processPayment(double amount) throws PaymentFailedException;
    String getPaymentMethod();
}

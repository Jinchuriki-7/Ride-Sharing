/**
 * CashPayment implements Payable interface (Concept 7: Interface & Concept 5: Polymorphism).
 */
public class CashPayment implements Payable {
    @Override
    public boolean processPayment(double amount) throws PaymentFailedException {
        if (amount <= 0) {
            throw new PaymentFailedException("Cash payment amount must be greater than 0 BDT.");
        }
        System.out.printf(Main.GREEN + "[OK]" + Main.RESET + " Cash payment of %.2f BDT received by driver.%n", amount);
        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "Cash";
    }
}

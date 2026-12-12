/**
 * DigitalPayment implements Payable interface (Concept 7: Interface & Concept 5: Polymorphism).
 * Supports bKash, Nagad, or Card.
 */
public class DigitalPayment implements Payable {
    private String providerName;
    private String accountNumber;

    public DigitalPayment(String providerName, String accountNumber) {
        this.providerName = providerName;
        this.accountNumber = accountNumber;
    }

    public String getProviderName() {
        return providerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    @Override
    public boolean processPayment(double amount) throws PaymentFailedException {
        if (amount <= 0) {
            throw new PaymentFailedException("Digital payment amount must be greater than 0 BDT.");
        }
        if (accountNumber == null || accountNumber.trim().length() < 5) {
            throw new PaymentFailedException("Invalid " + providerName + " account number!");
        }
        System.out.printf(Main.GREEN + "[OK]" + Main.RESET + " %.2f BDT paid via %s (%s).%n", amount, providerName, accountNumber);
        return true;
    }

    @Override
    public String getPaymentMethod() {
        return providerName + " (" + accountNumber + ")";
    }
}

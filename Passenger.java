import java.util.HashSet;

/**
 * Passenger class extends Person (Concept 4: Inheritance).
 * Uses HashSet (Concept 13: Collection Framework) to track unique promo codes used.
 */
public class Passenger extends Person {
    private HashSet<String> usedPromoCodes;

    // Default Constructor (Concept 2: Constructor)
    public Passenger() {
        super();
        this.usedPromoCodes = new HashSet<>();
    }

    // Parameterized Constructor
    public Passenger(String passengerId, String name, String phoneNumber) {
        super(passengerId, name, phoneNumber);
        this.usedPromoCodes = new HashSet<>();
    }

    // Backward-compatible getter/setter for passengerId
    public String getPassengerId() {
        return getId();
    }

    public void setPassengerId(String passengerId) {
        setId(passengerId);
    }

    public HashSet<String> getUsedPromoCodes() {
        return usedPromoCodes;
    }

    public boolean hasUsedPromo(String promoCode) {
        return usedPromoCodes.contains(promoCode.toUpperCase());
    }

    public void markPromoUsed(String promoCode) {
        usedPromoCodes.add(promoCode.toUpperCase());
    }

    // Polymorphic method overriding Person.displayRole()
    @Override
    public void displayRole() {
        System.out.println("Role: Passenger | Used Promos: " + usedPromoCodes.size());
    }

    // Display passenger information in aligned format
    public void displayPassengerInfo() {
        System.out.printf(ConsoleUI.CYAN + "%-11s" + ConsoleUI.RESET + " | %-25s | %-13s | Promos Used: %d%n",
                getId(), getName(), getPhoneNumber(), usedPromoCodes.size());
    }
}

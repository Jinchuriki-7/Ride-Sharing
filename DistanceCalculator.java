import java.util.HashMap;

/**
 * DistanceCalculator demonstrates Dependency (Concept 11) and HashMap (Concept 13).
 * Automatically determines distance between pickup and destination like real Uber/Pathao.
 */
public class DistanceCalculator {
    private static final HashMap<String, Double> KNOWN_ROUTES = new HashMap<>();

    static {
        // Intra-city Dhaka routes (KM)
        addRoute("dhanmondi", "gulshan", 8.5);
        addRoute("dhanmondi 27", "gulshan 2", 9.2);
        addRoute("banani", "uttara", 11.5);
        addRoute("mirpur", "motijheel", 13.0);
        addRoute("mirpur", "farmgate", 7.8);
        addRoute("uttara", "motijheel", 21.0);
        addRoute("bashundhara", "gulshan", 6.2);
        addRoute("mohammadpur", "banani", 9.4);

        // Inter-city Bangladesh routes (KM)
        addRoute("dhaka", "khulna", 215.0);
        addRoute("dhaka", "chittagong", 245.0);
        addRoute("dhaka", "sylhet", 240.0);
        addRoute("dhaka", "rajshahi", 250.0);
        addRoute("dhaka", "gazipur", 32.0);
        addRoute("dhaka", "narayanganj", 22.0);
    }

    private static void addRoute(String from, String to, double km) {
        KNOWN_ROUTES.put(from + "->" + to, km);
        KNOWN_ROUTES.put(to + "->" + from, km); // Bidirectional
    }

    /**
     * Automatically calculates distance in KM between pickup and destination.
     */
    public double calculateDistance(String pickup, String destination) throws InvalidDistanceException {
        if (pickup == null || destination == null) {
            throw new InvalidDistanceException("Pickup and destination are required to calculate distance.");
        }

        String p = pickup.trim().toLowerCase();
        String d = destination.trim().toLowerCase();

        if (p.equals(d)) {
            throw new InvalidDistanceException("Pickup location and destination cannot be the same!");
        }

        String key = p + "->" + d;
        if (KNOWN_ROUTES.containsKey(key)) {
            return KNOWN_ROUTES.get(key);
        }

        // Deterministic realistic city distance (3.5 KM to 25.0 KM) for any custom location pair
        int hash = Math.abs((p + ":" + d).hashCode());
        double estimatedKm = 3.5 + (hash % 215) / 10.0;
        return Math.round(estimatedKm * 10.0) / 10.0;
    }
}

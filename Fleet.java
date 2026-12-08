import java.util.ArrayList;

/**
 * Fleet class demonstrates Aggregation (Concept 9: Aggregation).
 * Fleet contains Vehicles and Drivers, but they are created externally and can exist independently.
 */
public class Fleet {
    private String fleetName;
    private ArrayList<Vehicle> vehicles; // Aggregation (has-a relationship)
    private ArrayList<Driver> drivers;   // Aggregation (has-a relationship)

    public Fleet(String fleetName) {
        this.fleetName = fleetName;
        this.vehicles = new ArrayList<>();
        this.drivers = new ArrayList<>();
    }

    public void addDriver(Driver driver) {
        if (driver != null) {
            drivers.add(driver);
        }
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null) {
            vehicles.add(vehicle);
        }
    }

    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }

    public ArrayList<Driver> getDrivers() {
        return drivers;
    }

    public String getFleetName() {
        return fleetName;
    }

    public Vehicle getVehicleByIndex(int index) throws IndexOutOfBoundsException {
        if (index < 1 || index > vehicles.size()) {
            throw new IndexOutOfBoundsException("Invalid vehicle selection option.");
        }
        return vehicles.get(index - 1);
    }

    public void displayAllVehicles() {
        System.out.println("\n--- " + fleetName + " Available Vehicles ---");
        for (int i = 0; i < vehicles.size(); i++) {
            System.out.print("[" + (i + 1) + "] ");
            vehicles.get(i).displayVehicleDetails();
        }
    }

    public void displayAllDrivers() {
        System.out.println("\n--- Registered Drivers ---");
        for (Driver d : drivers) {
            d.displayDriverInfo();
        }
    }
}

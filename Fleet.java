import java.util.*;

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
        System.out.println("\n\u001B[94m+-- \u001B[1m\u001B[97m" + fleetName + " - AVAILABLE VEHICLES\u001B[0m\u001B[94m ----------+\u001B[0m");
        System.out.println("\u001B[90m  #   | Type  | Reg No             | Rate          | Engine                    | Driver\u001B[0m");
        System.out.println("\u001B[90m  ----+-------+--------------------+---------------+---------------------------+-------------------------\u001B[0m");
        for (int i = 0; i < vehicles.size(); i++) {
            System.out.print("  \u001B[96m[" + (i + 1) + "]\u001B[0m | ");
            vehicles.get(i).displayVehicleDetails();
        }
    }

    public void displayAllDrivers() {
        System.out.println("\n\u001B[94m+-- \u001B[1m\u001B[97mREGISTERED DRIVERS\u001B[0m\u001B[94m -------------------------------------+\u001B[0m");
        System.out.println("\u001B[90m  ID     | Name               | Phone         | Rating  | Location\u001B[0m");
        System.out.println("\u001B[90m  -------+--------------------+---------------+---------+-----------------\u001B[0m");
        for (Driver d : drivers) {
            d.displayDriverInfo();
        }
    }
}

/**
 * Abstract class: Person
 * Demonstrates Abstraction (Concept 6) and Encapsulation (Concept 3).
 * Base class for Driver and Passenger (Concept 4: Inheritance).
 */
public abstract class Person {
    private String id;
    private String name;
    private String phoneNumber;

    // Default Constructor (Concept 2: Constructor)
    public Person() {
        this.id = "N/A";
        this.name = "Unknown";
        this.phoneNumber = "N/A";
    }

    // Parameterized Constructor (Concept 2: Constructor)
    public Person(String id, String name, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    // Getters and Setters (Concept 3: Encapsulation)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Abstract method to be overridden by subclasses (Concept 5 & 6)
    public abstract void displayRole();
}

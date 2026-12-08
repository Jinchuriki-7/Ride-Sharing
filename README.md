# Ride-Sharing / Cab Booking System (Mini Uber / Pathao)

A complete console-based Ride-Sharing System developed in Java demonstrating all core Object-Oriented Programming (OOP) principles, relationships, custom exception handling, and the Java Collection Framework.

## Concepts Implemented
1. **Class & Object**: Modular design across 24+ classes (`Driver`, `Passenger`, `Vehicle`, `Bike`, `Car`, `CNG`, `Ride`, `Route`, `Engine`, `Fleet`, etc.).
2. **Constructor**: Default, parameterized, overloaded, and copy constructors (`Driver`, `Passenger`, `Person`).
3. **Encapsulation**: `private` fields with `public` getters/setters and validation.
4. **Inheritance**: `Person` -> `Driver`, `Passenger`; `Vehicle` -> `Bike`, `Car`, `CNG`.
5. **Polymorphism**: Method overriding (`calculateFare`, `displayRole`) and method overloading (`calculateFare(distance, surgeMultiplier)`).
6. **Abstraction**: Abstract classes `Person` and `Vehicle`.
7. **Interface**: `Payable`, `Trackable`, `Discountable` implemented by `CashPayment`, `DigitalPayment`, `Driver`, and `Vehicle`.
8. **Association**: Bidirectional association between `Driver` and `Vehicle`, plus `Ride` with `Passenger` and `Driver`.
9. **Aggregation**: `Fleet` holds `ArrayList<Vehicle>` and `ArrayList<Driver>` where objects can exist independently.
10. **Composition**: `Vehicle` strictly owns `Engine`, and `Ride` strictly owns `Route`.
11. **Dependency**: `RideSharingSystem` uses `NotificationService` and `ReceiptPrinter` via method parameters.
12. **Exception Handling**: Custom checked exceptions (`InvalidRideException`, `InvalidDistanceException`, `PassengerNotFoundException`, `PaymentFailedException`) and `try-catch` blocks.
13. **Collection Framework**:
    - `ArrayList`: Stores `rideHistory`, `vehicles`, and `drivers`.
    - `HashMap`: Maps passenger IDs to `Passenger` objects for fast lookup.
    - `HashSet`: Tracks unique `visitedDestinations`, `validPromoCodes`, and `usedPromoCodes`.

## How to Run
```bash
javac *.java
java Main
```

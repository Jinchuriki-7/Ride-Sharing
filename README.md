# Ride-Sharing / Cab Booking System (Mini Uber / Pathao)

A console-based Ride-Sharing System developed in Java using core Object-Oriented Programming (OOP) concepts.

## Features
- **Passenger Registration & View**: Register passengers with ID, Name, and Phone.
- **Vehicle Fleet**: Choose between Bike (15 BDT/KM), Car (30 BDT/KM), and CNG (20 BDT/KM).
- **Ride Booking**: Book rides with automatic driver assignment and fare calculation.
- **Ride History & Total Earnings**: Track all completed rides and revenue.

## OOP Concepts Implemented
- **Abstraction**: Base abstract class Vehicle with abstract calculateFare(double distance).
- **Inheritance**: Bike, Car, and CNG extend Vehicle.
- **Polymorphism**: Dynamic fare calculation for each vehicle type.
- **Encapsulation**: Private fields with getters and setters.
- **Exception Handling**: Robust input validation and try-catch handling.

## How to Run
``bash
javac *.java
java Main
``

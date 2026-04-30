package Practices;

public class Vehicle {
    String make;
    String model;
    int year;
    String fuelType;

    // Constructor
    public Vehicle(String make, String model, int year, String fuelType) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
    }

    public double calculateFuelEfficiency() {
        return 0;
    }

    public double calculateDistance(double fuel) {
        return fuel * calculateFuelEfficiency();
    }

    public double getMaxSpeed() {
        return 0;
    }
}


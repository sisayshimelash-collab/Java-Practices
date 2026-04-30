class Vehicle {
    String make, model, fuelType;
    int year;

    Vehicle(String make, String model, int year, String fuelType) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
    }

    double fuelEfficiency() { return 0; }

    double distanceTraveled(double fuel) {
        return fuelEfficiency() * fuel;
    }

    double maxSpeed() { return 0; }

    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", "Corolla", 2022, "Petrol");

        System.out.println(car.fuelEfficiency());
        System.out.println(car.distanceTraveled(10));
        System.out.println(car.maxSpeed());
    }
}
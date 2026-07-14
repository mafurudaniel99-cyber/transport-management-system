package transport;

/**
 * Concrete Subclass representing a Cargo Truck.
 * Demonstrates: Inheritance and Method Overriding.
 * Developed by: Student 3 (Frontend/Logic Developer)
 */
public class Truck extends Vehicle {
    private static final double FARE_PER_KM = 400.0; // TZS per Kilometer (Higher due to weight)

    public Truck(String vehicleId, String model, int cargoTonnageCapacity) {
        super(vehicleId, model, cargoTonnageCapacity);
    }

    @Override
    public double calculateFare(double distance) {
        // Overrides parent method with heavy freight fare logistics
        return distance * FARE_PER_KM;
    }
}
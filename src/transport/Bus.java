package transport;

/**
 * Concrete Subclass representing a Passenger Bus.
 * Demonstrates: Inheritance and Method Overriding.
 * Developed by: Student 3 (Frontend/Logic Developer)
 */
public class Bus extends Vehicle {
    private static final double FARE_PER_KM = 150.0; // TZS per Kilometer

    public Bus(String vehicleId, String model, int capacity) {
        super(vehicleId, model, capacity);
    }

    @Override
    public double calculateFare(double distance) {
        // Overrides parent method with passenger-specific fare calculation
        return distance * FARE_PER_KM;
    }
}
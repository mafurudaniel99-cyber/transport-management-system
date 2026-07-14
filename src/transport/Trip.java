package transport;

/**
 * Manages the schedules linking Route, Driver, and Vehicle.
 * Demonstrates: Composition and Method Overloading.
 * Developed by: Student 4 (UI/UX & Data Modeler)
 */
public class Trip {
    private String tripId;
    private String routeName;
    private double distanceKm;
    private Vehicle assignedVehicle; // Composition component
    private Driver assignedDriver;   // Aggregation component
    private double standardCost;

    public Trip(String tripId, String routeName, double distanceKm, Vehicle vehicle, Driver driver) {
        this.tripId = tripId;
        this.routeName = routeName;
        this.distanceKm = distanceKm;
        this.assignedVehicle = vehicle;
        this.assignedDriver = driver;
        this.standardCost = vehicle.calculateFare(distanceKm); // Dynamic Method Invocation
        vehicle.setStatus("On Journey");
    }

    // Method Overloading Example 1: Standard computation
    public double calculateFinalQuote() {
        return this.standardCost;
    }

    // Method Overloading Example 2: Factoring priority express surcharges
    public double calculateFinalQuote(double expressSurchargePercent) {
        return this.standardCost + (this.standardCost * (expressSurchargePercent / 100.0));
    }

    public String getTripId() { return tripId; }
    public String getRouteName() { return routeName; }
    public Vehicle getAssignedVehicle() { return assignedVehicle; }
    public Driver getAssignedDriver() { return assignedDriver; }
}
package transport;

/**
 * Abstract Class representing a generic Fleet Vehicle.
 * Demonstrates: Encapsulation and Inheritance Parent.
 * Developed by: Student 2 (Backend Developer)
 */
public abstract class Vehicle implements Identifiable {
    private String vehicleId;
    private String model;
    private int capacity;
    private String status; // Available, On Journey, Maintenance

    public Vehicle(String vehicleId, String model, int capacity) {
        this.vehicleId = vehicleId;
        this.model = model;
        this.capacity = capacity;
        this.status = "Available";
    }

    // Abstract method to be overridden by subclasses (Polymorphism)
    public abstract double calculateFare(double distance);

    // Implementing Interface Methods
    @Override
    public String getId() { return this.vehicleId; }

    @Override
    public String getName() { return this.model + " [" + this.vehicleId + "]"; }

    // Encapsulation: Getters and Setters
    public String getVehicleId() { return vehicleId; }
    public String getModel() { return model; }
    public int getCapacity() { return capacity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
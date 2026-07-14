package transport;

/**
 * Entity representing a Driver.
 * Demonstrates: Aggregation relationship component.
 * Developed by: Student 4 (UI/UX & Data Modeler)
 */
public class Driver implements Identifiable {
    private String driverId;
    private String name;
    private String licenseNumber;

    public Driver(String driverId, String name, String licenseNumber) {
        this.driverId = driverId;
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    @Override
    public String getId() { return driverId; }

    @Override
    public String getName() { return name; }

    public String getLicenseNumber() { return licenseNumber; }

    public String getDriverId() {
        return driverId;
    }
}
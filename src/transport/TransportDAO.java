package transport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Data Access Object simulating a Persistent Database Layer.
 * Developed by: Student 5 (Business Analyst / Database Integration)
 */
public class TransportDAO {
    private Map<String, Vehicle> vehicleTable = new HashMap<>();
    private Map<String, Driver> driverTable = new HashMap<>();
    private List<Trip> tripTable = new ArrayList<>();

    public void saveVehicle(Vehicle v) {
        vehicleTable.put(v.getVehicleId(), v);
        System.out.println("[DATABASE INFO] INSERT INTO vehicle_fleet VALUES ('" + v.getVehicleId() + "', '" + v.getModel() + "') - SUCCESS.");
    }

    public void saveDriver(Driver d) {
        driverTable.put(d.getDriverId(), d);
        System.out.println("[DATABASE INFO] INSERT INTO driver_registry VALUES ('" + d.getDriverId() + "', '" + d.getName() + "') - SUCCESS.");
    }

    public void saveTrip(Trip t) {
        tripTable.add(t);
        System.out.println("[DATABASE INFO] TRANSACTION COMMITTED: Trip record " + t.getTripId() + " written to transaction logs successfully.");
    }

    public Vehicle findVehicle(String id) {
        System.out.println("[DATABASE INFO] SELECT * FROM vehicle_fleet WHERE id = '" + id + "' executed.");
        return vehicleTable.get(id);
    }

    public Driver findDriver(String id) {
        System.out.println("[DATABASE INFO] SELECT * FROM driver_registry WHERE id = '" + id + "' executed.");
        return driverTable.get(id);
    }

    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicleTable.values());
    }

    public List<Driver> getAllDrivers() {
        return new ArrayList<>(driverTable.values());
    }

    public List<Trip> getAllTrips() {
        return tripTable;
    }
}
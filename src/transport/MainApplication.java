package transport;

import java.util.Scanner;

/**
 * Main Controller executing runtime flow loop through console inputs.
 * Demonstrates: User Interaction via Scanner, Error Handling, and Seeding Data.
 * Developed by: Joint Team Review
 */
public class MainApplication {
    private static TransportDAO db = new TransportDAO();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedInitialTestingData();
        boolean operational = true;

        System.out.println("\n=======================================================");
        System.out.println("  WELCOME TO THE IFM TRANSPORT MANAGEMENT SYSTEM (TMS) ");
        System.out.println("=======================================================");

        while (operational) {
            System.out.println("\n--- MAIN OPERATIONAL DASHBOARD ---");
            System.out.println("1. View Registered Fleet Vehicles");
            System.out.println("2. View Registered Drivers");
            System.out.println("3. Schedule New Dispatch Trip (Composition)");
            System.out.println("4. Display Active Trip Assignments");
            System.out.println("5. Exit System");
            System.out.print("Select Operation Option (1-5): ");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    displayVehicles();
                    break;
                case "2":
                    displayDrivers();
                    break;
                case "3":
                    processTripCreation();
                    break;
                case "4":
                    displayTrips();
                    break;
                case "5":
                    operational = false;
                    System.out.println("\nClosing System Application Container. Goodbye!");
                    break;
                default:
                    System.out.println("[RUNTIME ERROR] Invalid choice. Please key in an option numeric range from 1 to 5.");
            }
        }
        scanner.close();
    }

    private static void seedInitialTestingData() {
        System.out.println("[INITIALIZING SYSTEM] Initializing mock memory data records...");
        db.saveVehicle(new Bus("V-101", "Scania Marcopolo", 65));
        db.saveVehicle(new Truck("V-202", "Mercedes-Benz Actros", 30));
        db.saveDriver(new Driver("D-01", "Daniel Mafuru", "DL-25599"));
        db.saveDriver(new Driver("D-02", "Asia Uways", "DL-25588"));
        System.out.println("[INITIALIZING SYSTEM] Seeding processes finalized.\n");
    }

    private static void displayVehicles() {
        System.out.println("\n--- FLEET REGISTER STATUS ---");
        for (Vehicle v : db.getAllVehicles()) {
            System.out.println("ID: " + v.getVehicleId() + " | Model: " + v.getModel() + " | Capacity: " + v.getCapacity() + " | Status: " + v.getStatus());
        }
    }

    private static void displayDrivers() {
        System.out.println("\n--- DRIVER REGISTRY RECORDS ---");
        for (Driver d : db.getAllDrivers()) {
            System.out.println("ID: " + d.getId() + " | Name: " + d.getName() + " | License Ref: " + d.getLicenseNumber());
        }
    }

    private static void processTripCreation() {
        System.out.println("\n--- DISPATCH SCHEDULING INTERFACE ---");
        System.out.print("Enter Unique Trip Reference ID: ");
        String tripId = scanner.nextLine().trim();

        System.out.print("Enter Route Name Description (e.g., Dar-to-Dodoma): ");
        String routeName = scanner.nextLine().trim();

        double distance = 0;
        while (true) {
            System.out.print("Enter Total Distance in Kilometers: ");
            try {
                distance = Double.parseDouble(scanner.nextLine().trim());
                if (distance <= 0) throw new NumberFormatException();
                break;
            } catch (NumberFormatException e) {
                System.out.println("[INPUT ERROR] Please provide a valid positive numerical distance metric configuration.");
            }
        }

        System.out.print("Enter Target Fleet Vehicle ID: ");
        String vehicleId = scanner.nextLine().trim();
        Vehicle vehicle = db.findVehicle(vehicleId);

        System.out.print("Enter Assigned Operator Driver ID: ");
        String driverId = scanner.nextLine().trim();
        Driver driver = db.findDriver(driverId);

        if (vehicle == null || driver == null) {
            System.out.println("[TRANSACTION FAILURE] Validation checks aborted. Stated Vehicle or Driver reference not found inside database schema tables.");
            return;
        }

        if (!vehicle.getStatus().equalsIgnoreCase("Available")) {
            System.out.println("[TRANSACTION FAILURE] Deployment declined. Selected resource " + vehicle.getModel() + " is busy on another trip.");
            return;
        }

        System.out.print("Is this an Express Priority Delivery dispatch? (yes/no): ");
        String expressChoice = scanner.nextLine().trim();

        Trip newTrip = new Trip(tripId, routeName, distance, vehicle, driver);

        double finalQuote;
        if (expressChoice.equalsIgnoreCase("yes")) {
            finalQuote = newTrip.calculateFinalQuote(15.0); // 15% surcharge overloading variant
            System.out.println("[INFO] Express variant selected. 15% standard mileage surcharge applied.");
        } else {
            finalQuote = newTrip.calculateFinalQuote(); // Standard overloading variant
        }

        db.saveTrip(newTrip);
        System.out.println("[SUCCESS] Dispatch trip deployed successfully. Total Computed Logistics Cost: " + finalQuote + " TZS.");
    }

    private static void displayTrips() {
        System.out.println("\n--- SYSTEM ACTIVE TRANSIT INVENTORY ---");
        if (db.getAllTrips().isEmpty()) {
            System.out.println("No active trips logged on system routes currently.");
            return;
        }
        for (Trip t : db.getAllTrips()) {
            System.out.println("Trip: " + t.getTripId() + " | Route: " + t.getRouteName() + " | Vehicle: " + t.getAssignedVehicle().getName() + " | Driver: " + t.getAssignedDriver().getName());
        }
    }
}
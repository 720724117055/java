class Vehicle {
    String registrationNumber;
    String vehicleType;
    static int totalVehicles = 0;

    Vehicle(String number, String type) {
        registrationNumber = number;
        vehicleType = type;
        totalVehicles++;
    }

    void displayDetails() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("--------------------------");
    }

    static void displayTotalVehicles() {
        System.out.println("Total Registered Vehicles: " + totalVehicles);
    }

    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }
}

public class VehicleRental{
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");
        Vehicle v4 = new Vehicle("TN04GH3456", "Bus");

        System.out.println("Vehicle Details:");

        v1.displayDetails();
        v2.displayDetails();
        v3.displayDetails();
        v4.displayDetails();

        Vehicle.displayTotalVehicles();

        System.out.println("\nCategory Comparison:");

        System.out.println("v1 and v2 belong to same category: "+ Vehicle.compareCategory(v1, v2));

        System.out.println("v1 and v3 belong to same category: " + Vehicle.compareCategory(v1, v3));

        System.out.println("v2 and v4 belong to same category: " + Vehicle.compareCategory(v2, v4));
    }
}

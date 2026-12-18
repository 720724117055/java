class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle engine started");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("General Vehicle Details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing completed");
    }
}

class PetrolCar extends Vehicle {

    public void startEngine() {
        System.out.println("Petrol engine ignition started");
    }

    public double calculateMileage() {
        return 18.5;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Petrol Car");
        System.out.println("Mileage: " + calculateMileage() + " km/litre");
    }
}

class ElectricCar extends Vehicle {

    public void startEngine() {
        System.out.println("Electric motor activated");
    }

    public double calculateMileage() {
        return 6.5;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Electric Car");
        System.out.println("Mileage: " + calculateMileage() + " km/kWh");
    }
}
class HybridCar extends Vehicle {

    public void startEngine() {
        System.out.println("Petrol and electric power activated");
    }
    public double calculateMileage() {
        return 25.0;
    }
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Hybrid Car");
        System.out.println("Mileage: " + calculateMileage() + " km/litre");
    }
}

public class VehicleControl{
    public static void main(String[] args) {
        Vehicle v;

        v = new PetrolCar();
        System.out.println("PETROL CAR");
        v.startEngine();
        v.displayVehicleDetails();
        System.out.println();
        v = new ElectricCar();
        System.out.println("ELECTRIC CAR");
        v.startEngine();
        v.displayVehicleDetails();
        System.out.println();
        v = new HybridCar();
        System.out.println("HYBRID CAR");
        v.startEngine();
        v.displayVehicleDetails();
        System.out.println();
        v.serviceVehicle();
    }
}

abstract class Vehicle {

    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }
    abstract double calculateRentalAmount(int days);
    void displayDetails(int days) {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental Amount: " +calculateRentalAmount(days));
    }
}

class Car extends Vehicle {

    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    double calculateRentalAmount(int days) {
        return rentalRate * days;
    }
}


class Bike extends Vehicle {
    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }
    double calculateRentalAmount(int days) {
        return (rentalRate * days) + 200;
    }
}
public class VehicleApplication{
    public static void main(String[] args) {
        Car c1 = new Car("KL65E5987", 2000);
        Bike b1 = new Bike("KL65E5987", 500);
        System.out.println("Car Rental Details");
        c1.displayDetails(3);
        System.out.println();
        System.out.println("Bike Rental Details");
        b1.displayDetails(3);
    }
}

class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;   

    Vehicle() {
        System.out.println("Vehicle default constructor called");
        registrationNumber = "Not Assigned";
        brand = "Unknown";
        rentPerDay = 0;
    }

    Vehicle(String registrationNumber, String brand,
            double rentPerDay) {
        System.out.println("Vehicle parameterized constructor called");
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }


    Vehicle(Vehicle v) {
        System.out.println("Vehicle copy constructor called");
        this.registrationNumber = v.registrationNumber;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    
    Car() {
        super();
        System.out.println("Car default constructor called");
        seats = 0;
        ac = false;
    }

    Car(String registrationNumber, String brand,
        double rentPerDay, int seats, boolean ac) {
        super(registrationNumber, brand, rentPerDay);
        System.out.println("Car parameterized constructor called");
        this.seats = seats;
        this.ac = ac;
    }

    Car(Car c) {
        super(c);
        System.out.println("Car copy constructor called");
        this.seats = c.seats;
        this.ac = c.ac;
    }

    double calculateRent(int days) {
        double total = rentPerDay * days;
        if (ac) {
            total = total + (total * 0.10);
        }
        return total;
    }

    void displayCar() {
        display();
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        System.out.println("\n--- Fully Specified Car ---");
        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);

        c1.displayCar();

        System.out.println("Rent for 3 days: " + c1.calculateRent(3));
        System.out.println("\n--- Placeholder Car ---");

        Car c2 = new Car();

        c2.displayCar();

        System.out.println("\n--- Cloned Car ---");

        Car c3 = new Car(c1);

        c3.displayCar();

        System.out.println("Rent for 2 days: " + c3.calculateRent(2));
    }
}


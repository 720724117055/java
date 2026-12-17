class Consumer {

    static double pricePerUnit = 5.50;
    int consumerNumber;
    int unitsConsumed;

    Consumer(int number, int units) {
        consumerNumber = number;
        unitsConsumed = units;
    }

    static void updateRate(double newRate) {
        pricePerUnit = newRate;
        System.out.println("Electricity rate updated to Rs. " + pricePerUnit);
    }

    static double calculateBill(int units) {
        return units * pricePerUnit;
    }
    void displayDetails() {
        System.out.println("\nConsumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Electricity Rate: Rs. " + pricePerUnit);
        System.out.println("Bill Amount: Rs. " + calculateBill(unitsConsumed));
    }
}

public class ElectricityBilling{
    public static void main(String[] args) {

        // Creating multiple consumer objects
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 150);

        System.out.println("Initial Electricity Rate: Rs. 5.50");

        c1.displayDetails();
        c2.displayDetails();
        c3.displayDetails();

        System.out.println("\n--- Rate Revision ---");
        Consumer.updateRate(7.00);

        System.out.println("\n--- Updated Bills ---");

        c1.displayDetails();
        c2.displayDetails();
        c3.displayDetails();

        System.out.println("\nBill for 50 units: Rs. " +Consumer.calculateBill(50));
    }
}

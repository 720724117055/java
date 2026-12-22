abstract class Payment {

    private final int transactionId;
    protected double amount;

    Payment(int transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    static void validateTransaction(int transactionId, double amount) {
        if (transactionId > 0 && amount > 0) {
            System.out.println("Transaction is valid.");
        } else {
            System.out.println("Invalid transaction!");
        }
    }
    void displayDetails() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Amount: " + amount);
    }
    abstract void processPayment();
}

class CreditCard extends Payment {

    CreditCard(int id, double amount) {
        super(id, amount);
    }
    void processPayment() {
        System.out.println("Processing Credit Card Payment...");
        System.out.println("Payment successful through Credit Card.");
    }
}

class UPI extends Payment {

    UPI(int id, double amount) {
        super(id, amount);
    }
    void processPayment() {
        System.out.println("Processing UPI Payment...");
        System.out.println("Payment successful through UPI.");
    }
}

class NetBanking extends Payment {

    NetBanking(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Processing Net Banking Payment...");
        System.out.println("Payment successful through Net Banking.");
    }
}

public class Ecommerce{

    public static void main(String[] args) {

        CreditCard c = new CreditCard(101, 5000);
        UPI u = new UPI(102, 2500);
        NetBanking n = new NetBanking(103, 7500);

        System.out.println("----- CREDIT CARD PAYMENT -----");
        Payment.validateTransaction(101, 5000);
        c.displayDetails();
        c.processPayment();

        System.out.println("\n----- UPI PAYMENT -----");
        Payment.validateTransaction(102, 2500);
        u.displayDetails();
        u.processPayment();

        System.out.println("\n----- NET BANKING PAYMENT -----");
        Payment.validateTransaction(103, 7500);
        n.displayDetails();
        n.processPayment();
    }
}

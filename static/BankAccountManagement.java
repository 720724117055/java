class BankAccount {
    int accountNumber;
    double balance;
    static double interestRate = 6.0;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void setInterestRate(double rate) {
        interestRate = rate;
    }

    static double calculateInterest(double balance) {
        return (balance * interestRate) / 100;
    }
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest Amount: " + calculateInterest(balance));
        System.out.println("------------------------");
    }
}

public class BankAccountManagement{
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);
        BankAccount a3 = new BankAccount(103, 30000);

        System.out.println("Initial Interest Rate: "+ BankAccount.interestRate + "%");

        a1.display();
        a2.display();
        a3.display();
        BankAccount.setInterestRate(8.0);

        System.out.println("\nAfter Changing Interest Rate:");
        System.out.println("New Interest Rate: "+ BankAccount.interestRate + "%");
        a1.display();
        a2.display();
        a3.display();
    }
}

class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    // Constructor
    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Display account details
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    double interestRate;
    double minimumBalance;

    // Constructor
    SavingsAccount(BankAccount account,
                   double interestRate,
                   double minimumBalance) {

        super(account.accountNumber,
              account.holderName,
              account.balance);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Withdraw method
    void withdraw(double amount) {

        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Withdrawal rejected!");
            System.out.println("Minimum balance must be maintained.");
        }
    }

    // Credit interest
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;

        System.out.println("Interest Credited: " + interest);
        System.out.println("Updated Balance: " + balance);
    }
}

public class Bankaccountupgrad{
    public static void main(String[] args) {

        // Creating existing bank account
        BankAccount b1 = new BankAccount(
            101, "Rahul", 10000
        );

        System.out.println("Existing Bank Account:");
        b1.display();

        System.out.println("\nSavings Account:");

        // Creating duplicate savings account
        SavingsAccount s1 = new SavingsAccount(
            b1, 5, 5000
        );

        s1.display();

        // Successful withdrawal
        System.out.println("\nFirst Withdrawal:");
        s1.withdraw(2000);

        // Rejected withdrawal
        System.out.println("\nSecond Withdrawal:");
        s1.withdraw(4000);

        // Credit interest
        System.out.println("\nInterest Details:");
        s1.creditInterest();
    }
}

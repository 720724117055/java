abstract class BankAccount {
    final int accountNumber;
    final double MIN_BALANCE = 5000;
    protected double balance;
    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }
    abstract void withdraw(double amount);
    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }
}
class SavingsAccount extends BankAccount {
    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MIN_BALANCE) {
            balance = balance - amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Withdrawal denied! Minimum balance of 5000 must be maintained.");
        }
    }
}
class CurrentAccount extends BankAccount {
    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance = balance - amount;
            System.out.println("Current account withdrawal successful");
        } else {
            System.out.println("Insufficient balance!");
        }
    }
}
public class Secure{

    public static void main(String[] args) {

        SavingsAccount s1 = new SavingsAccount(101, 20000);
        CurrentAccount c1 = new CurrentAccount(102, 30000);

        System.out.println("Savings Account Details");
        s1.deposit(5000);
        s1.withdraw(8000);
        s1.displayBalance();
        System.out.println();
        System.out.println("Current Account Details");
        c1.deposit(10000);
        c1.withdraw(35000);
        c1.displayBalance();
    }
}

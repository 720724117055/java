class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    protected double withdraw(double amount) {
        return balance;
    }
}
class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    protected double withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (balance - amount >= 5000) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        }
        else {
            System.out.println("Minimum balance of Rs.5000 must be maintained");
        }

        return balance;
    }
}
class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public double withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (amount <= balance + 50000) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        }
        else {
            System.out.println("Overdraft limit exceeded");
        }

        return balance;
    }
}
class SeniorCitizenAccount extends BankAccount {
    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    protected double withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (amount <= balance + 2000) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        }
        else {
            System.out.println("Withdrawal limit exceeded");
        }

        return balance;
    }
}
public class BankAccountManagement {
    public static void main(String[] args) {

        BankAccount account;
        account = new SavingsAccount(101, 20000);
        System.out.println("Savings Account");
        System.out.println("Account Number: " + account.accountNumber);
        System.out.println("Remaining Balance: Rs."+ account.withdraw(10000));

        System.out.println();
        account = new CurrentAccount(102, 30000);

        System.out.println("Current Account");
        System.out.println("Account Number: " + account.accountNumber);
        System.out.println("Remaining Balance: Rs." + account.withdraw(60000));

        System.out.println();
        account = new SeniorCitizenAccount(103, 10000);
        System.out.println("Senior Citizen Account");
        System.out.println("Account Number: " + account.accountNumber);
        System.out.println("Remaining Balance: Rs."
                + account.withdraw(11000));
    }
}

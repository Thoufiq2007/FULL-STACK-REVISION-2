
import java.util.Scanner;

class Account {
    int accountNumber;
    String holderName;
    double balance;

    Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account {
    SavingsAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    void displayDetails() {
        System.out.println("\n--- Savings Account ---");
        super.displayDetails();
        double interest = balance * 4 / 100;
        System.out.println("Interest (4%): " + interest);
        System.out.println("Total Balance: " + (balance + interest));
    }
}

class CurrentAccount extends Account {
    CurrentAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    void displayDetails() {
        System.out.println("\n--- Current Account ---");
        super.displayDetails();
        double charge = 500;
        System.out.println("Service Charge: " + charge);
        System.out.println("Balance After Charge: " + (balance - charge));
    }
}

class FixedDepositAccount extends Account {
    FixedDepositAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    void displayDetails() {
        System.out.println("\n--- Fixed Deposit Account ---");
        super.displayDetails();
        double interest = balance * 7 / 100;
        System.out.println("Interest (7%): " + interest);
        System.out.println("Maturity Amount: " + (balance + interest));
    }
}

public class W3T15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        if (balance < 0) {
            System.out.println("Invalid Balance");
            sc.close();
            return;
        }

        Account savings = new SavingsAccount(number, name, balance);
        Account current = new CurrentAccount(number, name, balance);
        Account fixed = new FixedDepositAccount(number, name, balance);

        savings.displayDetails();
        current.displayDetails();
        fixed.displayDetails();

        sc.close();
    }
}

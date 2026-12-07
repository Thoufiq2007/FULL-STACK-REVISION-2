
import java.util.Scanner;

class ATM {
    int accountNumber;
    private int pin;
    private double balance;

    ATM(int accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    boolean verifyPIN(int enteredPin) {
        return pin == enteredPin;
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Withdrawn Amount: " + amount);
            System.out.println("Remaining Balance: " + balance);
        }
    }

    void checkBalance() {
        System.out.println("Available Balance: " + balance);
    }
}

public class W3T7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ATM atm = new ATM(123456, 1234, 10000);

        System.out.print("Enter Account Number: ");
        int account = sc.nextInt();

        if (account != atm.accountNumber) {
            System.out.println("Invalid Account Number");
            sc.close();
            return;
        }

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (!atm.verifyPIN(enteredPin)) {
            System.out.println("Incorrect PIN");
            sc.close();
            return;
        }

        int choice;

        do {
            System.out.println("\n----- ATM MENU -----");
            System.out.println("1. Withdraw Cash");
            System.out.println("2. Balance Enquiry");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter withdrawal amount: ");
                    double amount = sc.nextDouble();
                    atm.withdraw(amount);
                    break;

                case 2:
                    atm.checkBalance();
                    break;

                case 3:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 3);

        sc.close();
    }
}

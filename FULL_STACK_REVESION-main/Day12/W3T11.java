
import java.util.Scanner;

class DigitalWallet {
    int userId;
    String username;
    double walletBalance;

    DigitalWallet(int userId, String username, double walletBalance) {
        this.userId = userId;
        this.username = username;
        this.walletBalance = walletBalance;
    }

    void addMoney(double amount) {
        if (amount > 0) {
            walletBalance += amount;
            System.out.println("Money added successfully");
            System.out.println("Updated Balance: " + walletBalance);
        } else {
            System.out.println("Invalid transaction amount");
        }
    }

    void makePayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid transaction amount");
        } else if (amount > walletBalance) {
            System.out.println("Insufficient wallet balance");
        } else {
            walletBalance -= amount;
            System.out.println("Payment successful");
            System.out.println("Remaining Balance: " + walletBalance);
        }
    }

    void displayDetails() {
        System.out.println("\nUser ID: " + userId);
        System.out.println("Username: " + username);
        System.out.println("Wallet Balance: " + walletBalance);
    }
}

public class W3T11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Username: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Wallet Balance: ");
        double balance = sc.nextDouble();

        if (balance < 0) {
            System.out.println("Invalid initial balance");
            sc.close();
            return;
        }

        DigitalWallet wallet = new DigitalWallet(id, name, balance);

        int choice;

        do {
            System.out.println("\n1. Add Money");
            System.out.println("2. Make Payment");
            System.out.println("3. Display Wallet Details");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to add: ");
                    double add = sc.nextDouble();
                    wallet.addMoney(add);
                    break;

                case 2:
                    System.out.print("Enter payment amount: ");
                    double payment = sc.nextDouble();
                    wallet.makePayment(payment);
                    break;

                case 3:
                    wallet.displayDetails();
                    break;

                case 4:
                    System.out.println("Thank you for using Digital Wallet");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}

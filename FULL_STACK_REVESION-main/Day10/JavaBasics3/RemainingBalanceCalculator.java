import java.util.Scanner;

public class RemainingBalanceCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter available amount: ");
        double balance = sc.nextDouble();
        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        double total = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter price of product " + i + ": ");
            total += sc.nextDouble();
        }
        if (balance < 0 || n < 0 || total < 0) System.out.println("Invalid input.");
        else if (total > balance) System.out.printf("Insufficient funds. Short by: %.2f%n", total - balance);
        else System.out.printf("Remaining balance: %.2f%n", balance - total);
    }
}

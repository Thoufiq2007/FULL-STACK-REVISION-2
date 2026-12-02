import java.util.Scanner;

public class MobileRechargeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Plans: 1. ₹199  2. ₹299  3. ₹399");
        System.out.print("Select plan (1-3): ");
        int choice = sc.nextInt();
        double amount;
        switch (choice) {
            case 1: amount = 199; break;
            case 2: amount = 299; break;
            case 3: amount = 399; break;
            default: System.out.println("Invalid plan."); return;
        }
        System.out.print("Enter tax percentage: ");
        double tax = sc.nextDouble();
        if (tax < 0) System.out.println("Invalid tax.");
        else System.out.printf("Final recharge amount: ₹%.2f%n", amount + amount * tax / 100);
    }
}

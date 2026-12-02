import java.util.Scanner;

public class SimpleInterestBankBalance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal, annual rate (%) and years: ");
        double principal = sc.nextDouble(), rate = sc.nextDouble(), years = sc.nextDouble();
        if (principal < 0 || rate < 0 || years < 0) System.out.println("Invalid input.");
        else {
            double interest = principal * rate * years / 100.0;
            System.out.printf("Simple interest: %.2f%nFinal balance: %.2f%n", interest, principal + interest);
        }
    }
}

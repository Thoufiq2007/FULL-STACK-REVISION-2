import java.util.Scanner;

public class FactorPairsFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int n = sc.nextInt();
        if (n <= 0) System.out.println("Invalid number.");
        else {
            for (int i = 1; i <= n / i; i++) if (n % i == 0) System.out.println(i + " x " + (n / i));
        }
    }
}

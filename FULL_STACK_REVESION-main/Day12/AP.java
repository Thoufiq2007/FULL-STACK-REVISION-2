
import java.util.Scanner;

public class AP {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first term: ");
        int a = sc.nextInt();

        System.out.print("Enter common difference: ");
        int d = sc.nextInt();

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int sum = 0;

        System.out.println("AP Series:");

        for (int i = 1; i <= n; i++) {

            int term = a + (i - 1) * d;

            System.out.print(term + " ");

            sum = sum + term;
        }

        System.out.println("\nSum: " + sum);

        sc.close();
    }
}

import java.util.Scanner;

public class CircularPrimeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int n = sc.nextInt();
        int digits = String.valueOf(Math.abs(n)).length(), value = n;
        boolean circular = n > 0;
        for (int i = 0; i < digits && circular; i++) {
            int x = value;
            if (x < 2) circular = false;
            for (int d = 2; d <= x / d && circular; d++) if (x % d == 0) circular = false;
            value = (value % 10) * (int)Math.pow(10, digits - 1) + value / 10;
        }
        System.out.println(circular ? "Circular prime" : "Not a circular prime");
    }
}

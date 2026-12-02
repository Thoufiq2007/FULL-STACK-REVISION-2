import java.util.Scanner;

public class KaprekarNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        long n = sc.nextLong();
        if (n < 0) { System.out.println("Not a Kaprekar number"); return; }
        long square = n * n, divisor = 10;
        while (divisor <= n) divisor *= 10;
        long left = square / divisor, right = square % divisor;
        System.out.println(n == 1 || (right > 0 && left + right == n) ? "Kaprekar number" : "Not a Kaprekar number");
    }
}

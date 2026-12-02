import java.util.Scanner;

public class FactorialTrailingZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        long n = sc.nextLong(), x = n, zeros = 0;
        if (n < 0) System.out.println("Enter a non-negative number.");
        else {
            while (x > 0) { x /= 5; zeros += x; }
            System.out.println("Trailing zeros in " + n + "! = " + zeros);
        }
    }
}

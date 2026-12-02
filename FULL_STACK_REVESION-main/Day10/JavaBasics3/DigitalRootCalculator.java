import java.util.Scanner;

public class DigitalRootCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        long n = sc.nextLong();
        if (n < 0) System.out.println("Invalid input.");
        else {
            while (n >= 10) {
                long sum = 0;
                while (n > 0) { sum += n % 10; n /= 10; }
                n = sum;
            }
            System.out.println("Digital root: " + n);
        }
    }
}

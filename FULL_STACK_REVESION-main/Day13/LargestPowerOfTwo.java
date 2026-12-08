import java.util.Scanner;

public class LargestPowerOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int power = 1;

        if (n < 1) {
            System.out.println("No positive power of 2");
        } else {
            while (power <= n / 2) {
                power = power * 2;
            }

            System.out.println("Largest Power of 2: " + power);
        }
    }
}
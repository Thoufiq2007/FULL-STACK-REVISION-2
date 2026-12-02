import java.util.Scanner;

public class SumOfPrimeFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int n = sc.nextInt(), sum = 0;
        if (n <= 1) { System.out.println("No prime factors"); return; }
        for (int p = 2; p <= n / p; p++) {
            while (n % p == 0) { sum += p; n /= p; }
        }
        if (n > 1) sum += n;
        System.out.println("Sum of prime factors (with repetition): " + sum);
    }
}

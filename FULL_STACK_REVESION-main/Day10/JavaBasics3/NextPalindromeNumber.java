import java.util.Scanner;

public class NextPalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long n = sc.nextLong(), candidate = n + 1;
        while (candidate >= 0) {
            long x = candidate, rev = 0;
            while (x > 0) { rev = rev * 10 + x % 10; x /= 10; }
            if (rev == candidate) { System.out.println("Next palindrome: " + candidate); break; }
            candidate++;
        }
    }
}

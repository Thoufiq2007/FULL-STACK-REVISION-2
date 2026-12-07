
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        long n = (long) num + 1;

        while (true) {
            long temp = n;
            long rev = 0;

            while (temp > 0) {
                long digit = temp % 10;
                rev = rev * 10 + digit;
                temp = temp / 10;
            }

            if (n == rev) {
                System.out.println("Next Palindrome: " + n);
                break;
            }

            n++;
        }

        sc.close();
    }
}

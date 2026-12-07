
import java.util.Scanner;

public class Digits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int prime = 0;
        int even = 0;
        int odd = 0;

        num = Math.abs(num);

        if (num == 0) {
            even++;
        }

        while (num > 0) {

            int digit = num % 10;

            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                prime++;
            }

            if (digit % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            num = num / 10;
        }

        System.out.println("Prime Digits: " + prime);
        System.out.println("Even Digits: " + even);
        System.out.println("Odd Digits: " + odd);

        sc.close();
    }
}

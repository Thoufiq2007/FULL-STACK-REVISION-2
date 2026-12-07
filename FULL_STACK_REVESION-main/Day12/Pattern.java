
import java.util.Scanner;

public class Pattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = num;
        int count = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        int divisor = 1;

        for (int i = 1; i < count; i++) {
            divisor = divisor * 10;
        }

        for (int i = 1; i <= count; i++) {
            int digit = num / divisor;

            for (int j = 1; j <= i; j++) {
                System.out.print(digit);
            }

            System.out.println();

            num = num % divisor;
            if (divisor > 1) {
                divisor = divisor / 10;
            }
        }

        sc.close();
    }
}
